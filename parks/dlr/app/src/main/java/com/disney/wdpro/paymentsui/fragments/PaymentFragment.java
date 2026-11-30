package com.disney.wdpro.paymentsui.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.park.model.FacilityAnalyticsNames;
import com.disney.wdpro.payments.models.Address;
import com.disney.wdpro.payments.models.AppConstant;
import com.disney.wdpro.payments.models.CheckoutPreviewResponse;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.paymentsui.constants.PaymentDisplayType;
import com.disney.wdpro.paymentsui.constants.PaymentNavigationState;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.di.PaymentsComponentProvider;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.service.DpayAnalyticsService;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.DpayDeviceIdHelper;
import com.disney.wdpro.paymentsui.utils.DpayListener;
import com.disney.wdpro.paymentsui.utils.EventObserver;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelKt;
import com.disney.wdpro.photopass_plus.analytics.PhotoPassAnalyticsConstants;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000Ð\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b7\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u0089\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r2\u00020\u000e2\u00020\u000f2\u00020\u0010:\u0006\u008a\u0002\u0089\u0002\u008b\u0002B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aH\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\"\u001a\u00020\u001a\"\b\b\u0000\u0010\u001e*\u00020\u001d2\u0006\u0010\u001f\u001a\u00028\u00002\b\b\u0002\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001aH\u0002¢\u0006\u0004\b$\u0010\u0012J+\u0010%\u001a\u00020\u001a\"\b\b\u0000\u0010\u001e*\u00020\u001d2\u0006\u0010\u001f\u001a\u00028\u00002\b\b\u0002\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b%\u0010#J\u000f\u0010&\u001a\u00020\u001aH\u0002¢\u0006\u0004\b&\u0010\u0012J\u0017\u0010)\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u001aH\u0002¢\u0006\u0004\b+\u0010\u0012J\u000f\u0010,\u001a\u00020\u001aH\u0002¢\u0006\u0004\b,\u0010\u0012J$\u00100\u001a\u00020\u001a2\u0012\u0010/\u001a\n\u0012\u0006\b\u0001\u0012\u00020.0-\"\u00020.H\u0082@¢\u0006\u0004\b0\u00101J\u001f\u00103\u001a\u00020\u001a2\u000e\u00102\u001a\n\u0012\u0006\b\u0001\u0012\u00020.0-H\u0002¢\u0006\u0004\b3\u00104J\u001b\u00107\u001a\u00020\u001a2\n\b\u0002\u00106\u001a\u0004\u0018\u000105H\u0002¢\u0006\u0004\b7\u00108J\u0019\u0010;\u001a\u00020\u001a2\b\u0010:\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\u0019\u0010B\u001a\u00020\u001a2\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u001aH\u0016¢\u0006\u0004\bD\u0010\u0012J\u000f\u0010E\u001a\u00020\u001aH\u0016¢\u0006\u0004\bE\u0010\u0012J-\u0010F\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bF\u0010GJ\r\u0010H\u001a\u00020 ¢\u0006\u0004\bH\u0010IJ\u0017\u0010L\u001a\u00020\u001a2\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010P\u001a\u00020\u001a2\b\u0010O\u001a\u0004\u0018\u00010N¢\u0006\u0004\bP\u0010QJ\u0015\u0010S\u001a\u00020\u001a2\u0006\u0010R\u001a\u000209¢\u0006\u0004\bS\u0010<J7\u0010Y\u001a\u00020\u001a2\u0006\u0010T\u001a\u00020=2\u0006\u0010U\u001a\u00020=2\u0006\u0010V\u001a\u00020=2\u0006\u0010W\u001a\u00020=2\b\b\u0002\u0010X\u001a\u00020=¢\u0006\u0004\bY\u0010ZJ\r\u0010[\u001a\u00020\u001a¢\u0006\u0004\b[\u0010\u0012J!\u0010\\\u001a\u00020\u001a2\u0012\u0010/\u001a\n\u0012\u0006\b\u0001\u0012\u00020.0-\"\u00020.¢\u0006\u0004\b\\\u00104J\u0015\u0010^\u001a\u00020\u001a2\u0006\u0010]\u001a\u00020'¢\u0006\u0004\b^\u0010*J\u0015\u0010^\u001a\u00020\u001a2\u0006\u0010]\u001a\u00020N¢\u0006\u0004\b^\u0010_J\u0015\u0010`\u001a\u00020\u001a2\u0006\u0010T\u001a\u00020=¢\u0006\u0004\b`\u0010aJ\r\u0010b\u001a\u00020\u001a¢\u0006\u0004\bb\u0010\u0012J\r\u0010c\u001a\u00020\u001a¢\u0006\u0004\bc\u0010\u0012J\r\u0010d\u001a\u00020\u001a¢\u0006\u0004\bd\u0010\u0012J\r\u0010e\u001a\u00020\u001a¢\u0006\u0004\be\u0010\u0012J\r\u0010f\u001a\u00020\u001a¢\u0006\u0004\bf\u0010\u0012J\u000f\u0010g\u001a\u00020\u001aH\u0016¢\u0006\u0004\bg\u0010\u0012J\u0017\u0010i\u001a\u00020\u001a2\u0006\u0010h\u001a\u00020NH\u0016¢\u0006\u0004\bi\u0010_J\u000f\u0010j\u001a\u00020\u001aH\u0016¢\u0006\u0004\bj\u0010\u0012J#\u0010m\u001a\u00020\u001a2\u0012\u0010l\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020=0kH\u0016¢\u0006\u0004\bm\u0010nJ!\u0010q\u001a\u00020\u001a2\u0006\u0010p\u001a\u00020o2\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\bq\u0010rJ!\u0010s\u001a\u00020\u001a2\u0006\u0010p\u001a\u00020o2\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\bs\u0010rJ\u000f\u0010t\u001a\u00020\u001aH\u0016¢\u0006\u0004\bt\u0010\u0012J\r\u0010u\u001a\u00020\u001a¢\u0006\u0004\bu\u0010\u0012J!\u0010v\u001a\u00020\u001a2\u0006\u0010p\u001a\u00020o2\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\bv\u0010rJ#\u0010x\u001a\u00020\u001a2\b\u0010w\u001a\u0004\u0018\u00010 2\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\bx\u0010yJ#\u0010z\u001a\u00020\u001a2\b\u0010w\u001a\u0004\u0018\u00010 2\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\bz\u0010yJ!\u0010{\u001a\u00020\u001a2\b\u0010w\u001a\u0004\u0018\u00010 2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b{\u0010yJ!\u0010|\u001a\u00020\u001a2\b\u0010w\u001a\u0004\u0018\u00010 2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b|\u0010yJ \u0010\u007f\u001a\u00020\u001a2\u0006\u0010}\u001a\u00020 2\u0006\u0010~\u001a\u00020 H\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001b\u0010\u0081\u0001\u001a\u00020\u001a2\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0005\b\u0081\u0001\u00108J\u001b\u0010\u0082\u0001\u001a\u00020\u001a2\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0005\b\u0082\u0001\u00108J\u001b\u0010\u0083\u0001\u001a\u00020\u001a2\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0005\b\u0083\u0001\u00108J\u001c\u0010\u0085\u0001\u001a\u00020\u001a2\t\u0010\u0084\u0001\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0005\b\u0085\u0001\u00108J$\u0010\u0088\u0001\u001a\u00020\u001a2\u0007\u0010\u0086\u0001\u001a\u0002052\u0007\u0010\u0087\u0001\u001a\u00020=H\u0016¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J-\u0010\u008b\u0001\u001a\u00020\u001a2\u0007\u0010\u0086\u0001\u001a\u0002052\u0007\u0010\u0087\u0001\u001a\u00020=2\u0007\u0010\u008a\u0001\u001a\u00020=H\u0016¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u0011\u0010\u008d\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b\u008d\u0001\u0010\u0012J\u001b\u0010\u008e\u0001\u001a\u00020\u001a2\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0005\b\u008e\u0001\u00108J\u001b\u0010\u0090\u0001\u001a\u00020\u001a2\u0007\u0010\u008f\u0001\u001a\u00020 H\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u001b\u0010\u0093\u0001\u001a\u00020\u001a2\u0007\u0010\u0092\u0001\u001a\u00020 H\u0016¢\u0006\u0006\b\u0093\u0001\u0010\u0091\u0001J\u001b\u0010\u0094\u0001\u001a\u00020\u001a2\b\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0005\b\u0094\u0001\u0010<J\u0011\u0010\u0095\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b\u0095\u0001\u0010\u0012J\u001b\u0010\u0096\u0001\u001a\u00020\u001a2\b\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0005\b\u0096\u0001\u0010<J\u0011\u0010\u0097\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b\u0097\u0001\u0010\u0012J\u0011\u0010\u0098\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b\u0098\u0001\u0010\u0012J\u0011\u0010\u0099\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b\u0099\u0001\u0010\u0012J\u0011\u0010\u009a\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b\u009a\u0001\u0010\u0012J\u0011\u0010\u009b\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b\u009b\u0001\u0010\u0012J\u0011\u0010\u009c\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b\u009c\u0001\u0010\u0012J\u0011\u0010\u009d\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b\u009d\u0001\u0010\u0012J\u0011\u0010\u009e\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b\u009e\u0001\u0010\u0012J\u0011\u0010\u009f\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b\u009f\u0001\u0010\u0012J\u0019\u0010 \u0001\u001a\u00020\u001a2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0005\b \u0001\u00108J\u0011\u0010¡\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b¡\u0001\u0010\u0012J\u0011\u0010¢\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b¢\u0001\u0010\u0012J\u0019\u0010£\u0001\u001a\u00020\u001a2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0005\b£\u0001\u00108J\u0019\u0010¤\u0001\u001a\u00020\u001a2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0005\b¤\u0001\u00108J\u0019\u0010¥\u0001\u001a\u00020\u001a2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0005\b¥\u0001\u00108J.\u0010ª\u0001\u001a\u00020\u001a2\u0007\u0010¦\u0001\u001a\u00020 2\u0011\u0010©\u0001\u001a\f\u0012\u0005\u0012\u00030¨\u0001\u0018\u00010§\u0001H\u0016¢\u0006\u0006\bª\u0001\u0010«\u0001J\u001b\u0010¬\u0001\u001a\u00020\u001a2\u0007\u0010¦\u0001\u001a\u00020 H\u0016¢\u0006\u0006\b¬\u0001\u0010\u0091\u0001J\u001a\u0010\u00ad\u0001\u001a\u00020\u001a2\u0007\u0010\u0084\u0001\u001a\u000205H\u0016¢\u0006\u0005\b\u00ad\u0001\u00108J'\u0010±\u0001\u001a\u00020\u001a2\u0007\u0010®\u0001\u001a\u00020 2\n\u0010°\u0001\u001a\u0005\u0018\u00010¯\u0001H\u0016¢\u0006\u0006\b±\u0001\u0010²\u0001J\u0011\u0010³\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b³\u0001\u0010\u0012J<\u0010·\u0001\u001a\u00020\u001a2\u0007\u0010´\u0001\u001a\u00020 2\n\u0010©\u0001\u001a\u0005\u0018\u00010µ\u00012\n\u0010°\u0001\u001a\u0005\u0018\u00010¯\u00012\u0007\u0010¶\u0001\u001a\u00020 H\u0016¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u001a\u0010º\u0001\u001a\u00020\u001a2\u0007\u0010¹\u0001\u001a\u000205H\u0016¢\u0006\u0005\bº\u0001\u00108J'\u0010¾\u0001\u001a\u00020\u001a2\u0007\u0010»\u0001\u001a\u00020 2\n\u0010½\u0001\u001a\u0005\u0018\u00010¼\u0001H\u0016¢\u0006\u0006\b¾\u0001\u0010¿\u0001J\u001c\u0010Â\u0001\u001a\u00020\u001a2\b\u0010Á\u0001\u001a\u00030À\u0001H\u0016¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J1\u0010Å\u0001\u001a\u00020\u001a2\b\u0010Á\u0001\u001a\u00030À\u00012\u0013\u0010Ä\u0001\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020=0kH\u0016¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J\u0011\u0010Ç\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\bÇ\u0001\u0010\u0012J\u001a\u0010È\u0001\u001a\u00020\u001a2\u0007\u0010\u0087\u0001\u001a\u00020=H\u0016¢\u0006\u0005\bÈ\u0001\u0010aJ\u0011\u0010É\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\bÉ\u0001\u0010\u0012J\u001b\u0010Ë\u0001\u001a\u00020\u001a2\u0007\u0010Ê\u0001\u001a\u00020 H\u0016¢\u0006\u0006\bË\u0001\u0010\u0091\u0001J0\u0010Í\u0001\u001a\u00020\u001a2\u0007\u0010\u0087\u0001\u001a\u00020=2\u0007\u0010Ì\u0001\u001a\u00020=2\n\u0010°\u0001\u001a\u0005\u0018\u00010¯\u0001H\u0016¢\u0006\u0006\bÍ\u0001\u0010Î\u0001J\u001b\u0010Ð\u0001\u001a\u00020\u001a2\u0007\u0010Ï\u0001\u001a\u00020 H\u0016¢\u0006\u0006\bÐ\u0001\u0010\u0091\u0001J\u0011\u0010Ñ\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\bÑ\u0001\u0010\u0012J\u001a\u0010Ò\u0001\u001a\u00020\u001a2\u0007\u0010\u0084\u0001\u001a\u000205H\u0016¢\u0006\u0005\bÒ\u0001\u00108R\u0019\u0010Ó\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u001c\u0010Ö\u0001\u001a\u0005\u0018\u00010Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R!\u0010Ø\u0001\u001a\n\u0012\u0006\b\u0001\u0012\u00020.0-8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bØ\u0001\u0010Ù\u0001R\u0019\u0010Ú\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010Ô\u0001R\u001a\u0010Ü\u0001\u001a\u00030Û\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÜ\u0001\u0010Ý\u0001R*\u0010ß\u0001\u001a\u00030Þ\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bß\u0001\u0010à\u0001\u001a\u0006\bá\u0001\u0010â\u0001\"\u0006\bã\u0001\u0010ä\u0001R\u0019\u0010å\u0001\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001R\u0019\u0010ç\u0001\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bç\u0001\u0010æ\u0001R\u0017\u0010V\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bV\u0010æ\u0001R\u0017\u0010W\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bW\u0010æ\u0001R\u0019\u0010è\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0001\u0010Ô\u0001R\u0019\u0010é\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bé\u0001\u0010Ô\u0001R\u0019\u0010ê\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bê\u0001\u0010Ô\u0001R\u0017\u0010X\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bX\u0010æ\u0001R\u001b\u0010ë\u0001\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0001\u0010ì\u0001R\u001a\u0010î\u0001\u001a\u00030í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R\u001a\u0010ñ\u0001\u001a\u00030ð\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bñ\u0001\u0010ò\u0001R\u001c\u0010ô\u0001\u001a\u0005\u0018\u00010ó\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bô\u0001\u0010õ\u0001R\u001c\u0010÷\u0001\u001a\u0005\u0018\u00010ö\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010ø\u0001R\u001c\u0010ú\u0001\u001a\u0005\u0018\u00010ù\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bú\u0001\u0010û\u0001R\u001c\u0010ý\u0001\u001a\u0005\u0018\u00010ü\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bý\u0001\u0010þ\u0001R\u001c\u0010\u0080\u0002\u001a\u0005\u0018\u00010ÿ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0002\u0010\u0081\u0002R#\u0010\u0084\u0002\u001a\f\u0012\u0005\u0012\u00030\u0083\u0002\u0018\u00010\u0082\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0002\u0010\u0085\u0002R\u001a\u0010\u0088\u0002\u001a\u0005\u0018\u00010Õ\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0086\u0002\u0010\u0087\u0002¨\u0006\u008c\u0002"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$OnPaymentCheckoutNavigationListener;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment$OnPaymentCheckoutNavigationListener;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$OnPaymentAddEditCreditNavigationListener;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment$OnPaymentAddEditCreditNavigationListener;", "Lcom/disney/wdpro/paymentsui/fragments/StoredValueFragment$OnPaymentAddEditStoredValueNavigationListener;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment$OnPaymentAddNewAddressNavigationListener;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentOptionsFragment$PaymentOptionsNavigationListener;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentDetailsFragment$OnPaymentDetailsNavigationListener;", "Lcom/disney/wdpro/paymentsui/fragments/AddressListCompactFragment$AddressListCompactNavigationListener;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardCompactFragment$GiftCardEventListener;", "Lcom/disney/wdpro/paymentsui/fragments/WalletFragment$WalletListener;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardCompactFragment$RewardsCardEventListener;", "Lcom/disney/wdpro/paymentsui/fragments/SaveDvicFragment$SaveDvicListener;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment$OnPaymentOneClickListener;", "Lcom/disney/wdpro/paymentsui/fragments/WalletConsentFragment$OnWalletConsentNavigationListener;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "setupView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Landroid/view/View;", "", "initDeviceId", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/fragment/app/Fragment;", "T", "fragment", "", "addToBackStack", "replaceFragment", "(Landroidx/fragment/app/Fragment;Z)V", "observeWalletRefresh", "replaceFragmentAndCleanBackStack", "popBackStack", "", "sessionLength", "startSessionTimer", "(D)V", "sessionNeedsExtending", "loadSession", "", "Lcom/disney/wdpro/payments/models/FraudParameter;", "additionalParameters", "preProcessCards", "([Lcom/disney/wdpro/payments/models/FraudParameter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newParameters", "viewModelProcessCards", "([Lcom/disney/wdpro/payments/models/FraudParameter;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "displayCard", "launchAddEditCreditCompactFragment", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "Lcom/disney/wdpro/payments/models/Address;", "address", "loadAddEditAddressCompactFragment", "(Lcom/disney/wdpro/payments/models/Address;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroyView", "onDestroy", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onBackPressed", "()Z", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "", "minutes", "extendSessionTTL", "(Ljava/lang/Integer;)V", "newAddress", "updateAddress", "token", "paymentClient", "authToken", "hmac", "hmacVersion", "reloadSession", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "launchCardIo", "processCards", PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_PRICE, "updatePrice", "(I)V", "updateAuthz", "(Ljava/lang/String;)V", "isReadyToPay", "launchGiftCardActivity", "launchRewardsCardActivity", "retainDataSingleReload", "clearDataAbandonOrder", "navigateBack", "height", "scrollToInputField", "doublePopBack", "", "images", "onLaunchStoredValueFragment", "(Ljava/util/Map;)V", "Lcom/disney/wdpro/payments/models/Session;", PaymentsConstants.EXTRA_SESSION, "onLaunchCreditFragmentFromCheckOut", "(Lcom/disney/wdpro/payments/models/Session;Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "onLaunchCreditFragmentFromCompact", "onReviewOrder", "unReview", "onLaunchCreditFragmentFromPaymentOptions", "isSecRequired", "onLaunchRewardsFragmentFromPaymentOptions", "(Ljava/lang/Boolean;Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "onLaunchGiftFragmentFromPaymentOptions", "navigateToEditGiftCardFromPaymentDetails", "navigateToEditRewardsCardFromPaymentDetails", "isEditMode", "isFromLanding", "navigateToSaveDvicFragment", "(ZZ)V", "onSaveCreditCard", "onOverrideCreditCompact", "onSaveCreditCompact", "card", "addStoredValueEvent", "pendingNewRewardsCard", "title", "navigateToAddBackupPayment", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Ljava/lang/String;)V", "walletHeader", "navigateToWalletFromAddStoredValueCardCard", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Ljava/lang/String;Ljava/lang/String;)V", "navigateToPaymentCompactFromAddStoredValueCardAndCleanStack", "onAddStoredValueCard", "shouldDisplay", "onShowWarningDialog", "(Z)V", "showWarning", "onScannerTimeout", "addNewAddressOrEdit", "navigateToAddressList", "navigateToAddEditAddress", "onLaunchPaymentDetails", "onSaveAddress", "navigateToWalletFragmentAndCleanStack", "navigateToWalletFragment", "onLaunchEditDvicFragmentFromWallet", "onLaunchEditDvicFragmentFromDetails", "navigateToPaymentOptionsFromPaymentDetails", "navigateToPaymentOptionsFromEmptyPaymentDetails", "navigateToPaymentOptionsFragment", "navigateToEditCardFromWallet", "navigateToPaymentOptionsFromWallet", "navigateToPaymentCompactFromWalletAndCleanStack", "navigateToAddRewardsCardFromWallet", "navigateToEditRewardsCardFromWallet", "navigateToEditGiftCardFromWallet", "ready", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "cards", "onReadyToProcess", "(ZLjava/util/List;)V", "onCanModifyAmount", "onAppliedAmountChange", "loaded", "", "error", "onSessionLoaded", "(ZLjava/lang/Throwable;)V", "onRejectConsent", "processed", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "canRetry", "onCardsProcessed", "(ZLcom/disney/wdpro/payments/models/ProcessedCards;Ljava/lang/Throwable;Z)V", "removed", "onCardsRemoved", "isAvailable", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "cardTypeToPreSelect", "canUseNavLink", "(ZLcom/disney/wdpro/payments/models/enums/CardTypeEnum;)V", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "event", "onUserEvent", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;)V", "contextMap", "trackAction", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Ljava/util/Map;)V", "launchWalletConsentFlow", "updatePaymentHeader", "onLaunchWalletMergeCompleted", "loading", "onLoading", "subtitle", "onError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "compact", "isViewCompact", "onCameraRequest", "onOneClickPaymentEvent", "isCurrentlyCompact", "Z", "Lrm/m;", "_binding", "Lrm/m;", "tempFraudParameter", "[Lcom/disney/wdpro/payments/models/FraudParameter;", "retainData", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "viewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "viewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "sessionToken", "Ljava/lang/String;", "clientId", "useLoader", "displayAsNested", "displayFormOnly", "rootView", "Landroid/view/View;", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "displayStyle", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$OnPaymentReadyListener;", "onPaymentReadyListener", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$OnPaymentReadyListener;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment;", "payFrag", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment;", "payCompactFrag", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment;", "creditCompactFrag", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment;", "creditFrag", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment;", "oneClickFrag", "Lcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment;", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "analyticsService", "Ljava/lang/Class;", "getBinding", "()Lrm/m;", "binding", "Companion", "OnPaymentReadyListener", FacilityAnalyticsNames.CHECKOUT, "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentFragment.kt\ncom/disney/wdpro/paymentsui/fragments/PaymentFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,957:1\n1#2:958\n*E\n"})
public final class PaymentFragment extends com.disney.wdpro.commons.f implements PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener, PaymentCompactFragment.OnPaymentCheckoutNavigationListener, AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener, AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener, StoredValueFragment.OnPaymentAddEditStoredValueNavigationListener, AddEditAddressCompactFragment.OnPaymentAddNewAddressNavigationListener, PaymentOptionsFragment.PaymentOptionsNavigationListener, PaymentDetailsFragment.OnPaymentDetailsNavigationListener, AddressListCompactFragment.AddressListCompactNavigationListener, AddEditGiftCardCompactFragment.GiftCardEventListener, WalletFragment.WalletListener, AddEditRewardsCardCompactFragment.RewardsCardEventListener, SaveDvicFragment.SaveDvicListener, PaymentOneClickFragment.OnPaymentOneClickListener, WalletConsentFragment.OnWalletConsentNavigationListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private rm.m _binding;

    @Nullable
    private Class<DpayAnalyticsService> analyticsService;
    private String authToken;
    private String clientId;

    @Nullable
    private AddEditCreditCompactFragment creditCompactFrag;

    @Nullable
    private AddEditCreditCardFragment creditFrag;
    private boolean displayAsNested;
    private boolean displayFormOnly;
    private String hmac;
    private boolean isCurrentlyCompact;
    private OnPaymentReadyListener onPaymentReadyListener;

    @Nullable
    private PaymentOneClickFragment oneClickFrag;

    @Nullable
    private PaymentCompactFragment payCompactFrag;

    @Nullable
    private PaymentCheckoutFragment payFrag;
    private boolean retainData;

    @Nullable
    private View rootView;
    private String sessionToken;
    private FraudParameter[] tempFraudParameter;
    private boolean useLoader;
    private PaymentViewModel viewModel;

    @Inject
    public PaymentViewModelFactory viewModelFactory;

    @NotNull
    private String hmacVersion = "0";

    @NotNull
    private PaymentDisplayType displayStyle = PaymentDisplayType.HYPERION;

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$Checkout;", "", "<init>", "()V", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$Checkout$PaymentPreviewInterface;", "callback", "Lcom/disney/wdpro/payments/models/CheckoutPreviewResponse;", "cardData", "", "handleOneClickResponse", "(Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$Checkout$PaymentPreviewInterface;Lcom/disney/wdpro/payments/models/CheckoutPreviewResponse;)V", "", "error", "handleOneClickError", "(Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$Checkout$PaymentPreviewInterface;Ljava/lang/Throwable;)V", "Landroidx/fragment/app/r;", "activity", "", "authToken", "clientId", "paymentPreviewObject", AppConstant.PREVIEW, "(Landroidx/fragment/app/r;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$Checkout$PaymentPreviewInterface;)V", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "viewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "viewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "PaymentPreviewInterface", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Checkout {
        private PaymentViewModel viewModel;

        @Inject
        public PaymentViewModelFactory viewModelFactory;

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$Checkout$PaymentPreviewInterface;", "", "previewCallback", "", "isOneClickEligible", "", "hasUnconsentedWalletCards", "previewErrorCallback", "error", "", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public interface PaymentPreviewInterface {
            void previewCallback(boolean isOneClickEligible, boolean hasUnconsentedWalletCards);

            void previewErrorCallback(@Nullable Throwable error);
        }

        private final void handleOneClickError(PaymentPreviewInterface callback, Throwable error) {
            callback.previewErrorCallback(error);
        }

        private final void handleOneClickResponse(PaymentPreviewInterface callback, CheckoutPreviewResponse cardData) {
            callback.previewCallback(cardData.isOneClickEligible(), cardData.hasUnconsentedWalletCards);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void preview$lambda$0(Checkout checkout, androidx.fragment.app.r rVar, PaymentPreviewInterface paymentPreviewInterface, CheckoutPreviewResponse checkoutPreviewResponse) {
            if (checkoutPreviewResponse != null) {
                PaymentViewModel paymentViewModel = checkout.viewModel;
                PaymentViewModel paymentViewModel2 = null;
                if (paymentViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel = null;
                }
                paymentViewModel.getOneClickCardData().removeObservers(rVar);
                PaymentViewModel paymentViewModel3 = checkout.viewModel;
                if (paymentViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    paymentViewModel2 = paymentViewModel3;
                }
                paymentViewModel2.clearOneClickCardData$dpay_ui_release();
                checkout.handleOneClickResponse(paymentPreviewInterface, checkoutPreviewResponse);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void preview$lambda$1(Checkout checkout, androidx.fragment.app.r rVar, PaymentPreviewInterface paymentPreviewInterface, Throwable th) {
            if (th != null) {
                PaymentViewModel paymentViewModel = checkout.viewModel;
                PaymentViewModel paymentViewModel2 = null;
                if (paymentViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel = null;
                }
                paymentViewModel.getOneClickError().removeObservers(rVar);
                PaymentViewModel paymentViewModel3 = checkout.viewModel;
                if (paymentViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    paymentViewModel2 = paymentViewModel3;
                }
                paymentViewModel2.clearOneClickError$dpay_ui_release();
                checkout.handleOneClickError(paymentPreviewInterface, th);
            }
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

        public final void preview(@NotNull final androidx.fragment.app.r activity, @NotNull String authToken, @NotNull String clientId, @NotNull final PaymentPreviewInterface paymentPreviewObject) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(authToken, "authToken");
            Intrinsics.checkNotNullParameter(clientId, "clientId");
            Intrinsics.checkNotNullParameter(paymentPreviewObject, "paymentPreviewObject");
            ComponentCallbacks2 application = activity.getApplication();
            Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.di.PaymentsComponentProvider");
            ((PaymentsComponentProvider) application).getPaymentsComponent().inject(this);
            PaymentViewModel paymentViewModel = (PaymentViewModel) androidx.lifecycle.v1.f(activity, getViewModelFactory()).a(PaymentViewModel.class);
            this.viewModel = paymentViewModel;
            PaymentViewModel paymentViewModel2 = null;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            }
            paymentViewModel.getOneClickCardData().observe(activity, new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.g8
                public final void onChanged(Object obj) {
                    PaymentFragment.Checkout.preview$lambda$0(this.a, activity, paymentPreviewObject, (CheckoutPreviewResponse) obj);
                }
            });
            PaymentViewModel paymentViewModel3 = this.viewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel3 = null;
            }
            paymentViewModel3.getOneClickError().observe(activity, new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.h8
                public final void onChanged(Object obj) {
                    PaymentFragment.Checkout.preview$lambda$1(this.a, activity, paymentPreviewObject, (Throwable) obj);
                }
            });
            PaymentViewModel paymentViewModel4 = this.viewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                paymentViewModel2 = paymentViewModel4;
            }
            paymentViewModel2.loadSessionPreview$dpay_ui_release(authToken, clientId);
        }

        public final void setViewModelFactory(@NotNull PaymentViewModelFactory paymentViewModelFactory) {
            Intrinsics.checkNotNullParameter(paymentViewModelFactory, "<set-?>");
            this.viewModelFactory = paymentViewModelFactory;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jp\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\fH\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "sessionToken", "", "paymentClient", "authToken", "hmac", "useLoader", "", "displayAsNested", "displayStyle", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "formOnly", "hmacVersion", "analyticsService", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "shouldRetainData", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPaymentFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentFragment.kt\ncom/disney/wdpro/paymentsui/fragments/PaymentFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,957:1\n1#2:958\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ PaymentFragment newInstance$default(Companion companion, String str, String str2, String str3, String str4, boolean z, boolean z2, PaymentDisplayType paymentDisplayType, boolean z3, String str5, DpayAnalyticsService dpayAnalyticsService, boolean z4, int i, Object obj) {
            if ((i & 16) != 0) {
                z = false;
            }
            if ((i & 32) != 0) {
                z2 = false;
            }
            if ((i & 64) != 0) {
                paymentDisplayType = PaymentDisplayType.HYPERION;
            }
            if ((i & 128) != 0) {
                z3 = false;
            }
            if ((i & 256) != 0) {
                str5 = "1";
            }
            if ((i & 512) != 0) {
                dpayAnalyticsService = null;
            }
            if ((i & 1024) != 0) {
                z4 = false;
            }
            return companion.newInstance(str, str2, str3, str4, z, z2, paymentDisplayType, z3, str5, dpayAnalyticsService, z4);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final PaymentFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            Intrinsics.checkNotNullParameter(str, "sessionToken");
            Intrinsics.checkNotNullParameter(str2, "paymentClient");
            Intrinsics.checkNotNullParameter(str3, "authToken");
            Intrinsics.checkNotNullParameter(str4, "hmac");
            return newInstance$default(this, str, str2, str3, str4, false, false, null, false, null, null, false, 2032, null);
        }

        private Companion() {
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final PaymentFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z) {
            Intrinsics.checkNotNullParameter(str, "sessionToken");
            Intrinsics.checkNotNullParameter(str2, "paymentClient");
            Intrinsics.checkNotNullParameter(str3, "authToken");
            Intrinsics.checkNotNullParameter(str4, "hmac");
            return newInstance$default(this, str, str2, str3, str4, z, false, null, false, null, null, false, 2016, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final PaymentFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(str, "sessionToken");
            Intrinsics.checkNotNullParameter(str2, "paymentClient");
            Intrinsics.checkNotNullParameter(str3, "authToken");
            Intrinsics.checkNotNullParameter(str4, "hmac");
            return newInstance$default(this, str, str2, str3, str4, z, z2, null, false, null, null, false, 1984, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final PaymentFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, boolean z2, @NotNull PaymentDisplayType paymentDisplayType) {
            Intrinsics.checkNotNullParameter(str, "sessionToken");
            Intrinsics.checkNotNullParameter(str2, "paymentClient");
            Intrinsics.checkNotNullParameter(str3, "authToken");
            Intrinsics.checkNotNullParameter(str4, "hmac");
            Intrinsics.checkNotNullParameter(paymentDisplayType, "displayStyle");
            return newInstance$default(this, str, str2, str3, str4, z, z2, paymentDisplayType, false, null, null, false, 1920, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final PaymentFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, boolean z2, @NotNull PaymentDisplayType paymentDisplayType, boolean z3) {
            Intrinsics.checkNotNullParameter(str, "sessionToken");
            Intrinsics.checkNotNullParameter(str2, "paymentClient");
            Intrinsics.checkNotNullParameter(str3, "authToken");
            Intrinsics.checkNotNullParameter(str4, "hmac");
            Intrinsics.checkNotNullParameter(paymentDisplayType, "displayStyle");
            return newInstance$default(this, str, str2, str3, str4, z, z2, paymentDisplayType, z3, null, null, false, 1792, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final PaymentFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, boolean z2, @NotNull PaymentDisplayType paymentDisplayType, boolean z3, @NotNull String str5) {
            Intrinsics.checkNotNullParameter(str, "sessionToken");
            Intrinsics.checkNotNullParameter(str2, "paymentClient");
            Intrinsics.checkNotNullParameter(str3, "authToken");
            Intrinsics.checkNotNullParameter(str4, "hmac");
            Intrinsics.checkNotNullParameter(paymentDisplayType, "displayStyle");
            Intrinsics.checkNotNullParameter(str5, "hmacVersion");
            return newInstance$default(this, str, str2, str3, str4, z, z2, paymentDisplayType, z3, str5, null, false, 1536, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final PaymentFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, boolean z2, @NotNull PaymentDisplayType paymentDisplayType, boolean z3, @NotNull String str5, @Nullable DpayAnalyticsService dpayAnalyticsService) {
            Intrinsics.checkNotNullParameter(str, "sessionToken");
            Intrinsics.checkNotNullParameter(str2, "paymentClient");
            Intrinsics.checkNotNullParameter(str3, "authToken");
            Intrinsics.checkNotNullParameter(str4, "hmac");
            Intrinsics.checkNotNullParameter(paymentDisplayType, "displayStyle");
            Intrinsics.checkNotNullParameter(str5, "hmacVersion");
            return newInstance$default(this, str, str2, str3, str4, z, z2, paymentDisplayType, z3, str5, dpayAnalyticsService, false, 1024, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final PaymentFragment newInstance(@NotNull String sessionToken, @NotNull String paymentClient, @NotNull String authToken, @NotNull String hmac, boolean useLoader, boolean displayAsNested, @NotNull PaymentDisplayType displayStyle, boolean formOnly, @NotNull String hmacVersion, @Nullable DpayAnalyticsService analyticsService, boolean shouldRetainData) {
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            Intrinsics.checkNotNullParameter(paymentClient, "paymentClient");
            Intrinsics.checkNotNullParameter(authToken, "authToken");
            Intrinsics.checkNotNullParameter(hmac, "hmac");
            Intrinsics.checkNotNullParameter(displayStyle, "displayStyle");
            Intrinsics.checkNotNullParameter(hmacVersion, "hmacVersion");
            PaymentFragment paymentFragment = new PaymentFragment();
            Bundle bundle = new Bundle();
            bundle.putString("token", sessionToken);
            bundle.putString("clientId", paymentClient);
            bundle.putString("authToken", authToken);
            bundle.putString("hmacToken", hmac);
            bundle.putBoolean("useLoader", useLoader);
            bundle.putBoolean("displayAsNested", displayAsNested);
            bundle.putSerializable(PaymentsConstants.DISPLAY_STYLE, displayStyle);
            bundle.putBoolean("displayFormOnly", formOnly);
            bundle.putString("hmacVersion", hmacVersion);
            bundle.putBoolean("shouldRetainData", shouldRetainData);
            if (analyticsService != null) {
                bundle.putSerializable(PaymentsConstants.CLIENT_INTERFACE, analyticsService.getClass());
            }
            paymentFragment.setArguments(bundle);
            return paymentFragment;
        }
    }

    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0005H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\u001a\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J.\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u0005H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J$\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00182\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001cH\u0016J\b\u0010\u001f\u001a\u00020\u0003H\u0016J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0005H\u0016J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u0005H\u0016J\b\u0010'\u001a\u00020\u0003H\u0016J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016J\u001a\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u00052\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u0010\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u001cH\u0016¨\u0006/À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$OnPaymentReadyListener;", "Lcom/disney/wdpro/paymentsui/utils/DpayListener;", "onReadyToProcess", "", "ready", "", "cards", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "onCanModifyAmount", "canModify", "onAppliedAmountChange", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "onSessionLoaded", "loaded", "error", "", "onCardsProcessed", "processed", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "canRetry", "onUserEvent", "event", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "trackAction", "contextMap", "", "", "updatePaymentHeader", "title", "sessionNeedsExtending", "onTimerStarted", "minutes", "", "onLoading", "loading", "isViewCompact", "compact", "onCameraRequest", "onOneClickPaymentEvent", "canUseNavLink", "available", "cardTypeToPreSelect", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "displayErrorMessage", "message", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnPaymentReadyListener extends DpayListener {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static void canUseNavLink(@NotNull OnPaymentReadyListener onPaymentReadyListener, boolean z, @Nullable CardTypeEnum cardTypeEnum) {
                OnPaymentReadyListener.super.canUseNavLink(z, cardTypeEnum);
            }

            @Deprecated
            public static void displayErrorMessage(@NotNull OnPaymentReadyListener onPaymentReadyListener, @NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "message");
                OnPaymentReadyListener.super.displayErrorMessage(str);
            }

            @Deprecated
            public static void isViewCompact(@NotNull OnPaymentReadyListener onPaymentReadyListener, boolean z) {
                OnPaymentReadyListener.super.isViewCompact(z);
            }

            @Deprecated
            public static void onCameraRequest(@NotNull OnPaymentReadyListener onPaymentReadyListener) {
                OnPaymentReadyListener.super.onCameraRequest();
            }

            @Deprecated
            public static void onError(@NotNull OnPaymentReadyListener onPaymentReadyListener, @NotNull String str, @NotNull String str2, @Nullable Throwable th) {
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, "subtitle");
                OnPaymentReadyListener.super.onError(str, str2, th);
            }

            @Deprecated
            public static void onLoading(@NotNull OnPaymentReadyListener onPaymentReadyListener, boolean z) {
                OnPaymentReadyListener.super.onLoading(z);
            }

            @Deprecated
            public static void onOneClickPaymentEvent(@NotNull OnPaymentReadyListener onPaymentReadyListener, @NotNull DisplayCard displayCard) {
                Intrinsics.checkNotNullParameter(displayCard, "card");
                OnPaymentReadyListener.super.onOneClickPaymentEvent(displayCard);
            }

            @Deprecated
            public static void onTimerStarted(@NotNull OnPaymentReadyListener onPaymentReadyListener, double d) {
                OnPaymentReadyListener.super.onTimerStarted(d);
            }

            @Deprecated
            public static void onUserEvent(@NotNull OnPaymentReadyListener onPaymentReadyListener, @NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent) {
                Intrinsics.checkNotNullParameter(paymentsAnalyticsEvent, "event");
                OnPaymentReadyListener.super.onUserEvent(paymentsAnalyticsEvent);
            }

            @Deprecated
            public static void sessionNeedsExtending(@NotNull OnPaymentReadyListener onPaymentReadyListener) {
                OnPaymentReadyListener.super.sessionNeedsExtending();
            }

            @Deprecated
            public static void trackAction(@NotNull OnPaymentReadyListener onPaymentReadyListener, @NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent, @NotNull Map<String, String> map) {
                Intrinsics.checkNotNullParameter(paymentsAnalyticsEvent, "event");
                Intrinsics.checkNotNullParameter(map, "contextMap");
                OnPaymentReadyListener.super.trackAction(paymentsAnalyticsEvent, map);
            }

            @Deprecated
            public static void updatePaymentHeader(@NotNull OnPaymentReadyListener onPaymentReadyListener, @NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "title");
                OnPaymentReadyListener.super.updatePaymentHeader(str);
            }
        }

        static /* synthetic */ void onCardsProcessed$default(OnPaymentReadyListener onPaymentReadyListener, boolean z, ProcessedCards processedCards, Throwable th, boolean z2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onCardsProcessed");
            }
            if ((i & 8) != 0) {
                z2 = true;
            }
            onPaymentReadyListener.onCardsProcessed(z, processedCards, th, z2);
        }

        default void canUseNavLink(boolean available, @Nullable CardTypeEnum cardTypeToPreSelect) {
        }

        default void displayErrorMessage(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
        }

        default void isViewCompact(boolean compact) {
        }

        void onAppliedAmountChange(@NotNull DisplayCard card);

        default void onCameraRequest() {
        }

        void onCanModifyAmount(boolean canModify);

        void onCardsProcessed(boolean processed, @Nullable ProcessedCards cards, @Nullable Throwable error, boolean canRetry);

        default void onLoading(boolean loading) {
        }

        default void onOneClickPaymentEvent(@NotNull DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
        }

        void onReadyToProcess(boolean ready, @Nullable List<BasicCardDetails> cards);

        void onSessionLoaded(boolean loaded, @Nullable Throwable error);

        default void onTimerStarted(double minutes) {
        }

        default void onUserEvent(@NotNull PaymentsAnalyticsEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
        }

        default void sessionNeedsExtending() {
        }

        default void trackAction(@NotNull PaymentsAnalyticsEvent event, @NotNull Map<String, String> contextMap) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        }

        default void updatePaymentHeader(@NotNull String title) {
            Intrinsics.checkNotNullParameter(title, "title");
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PaymentDisplayType.values().length];
            try {
                iArr[PaymentDisplayType.HYPERION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaymentDisplayType.SHOP_DISNEY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PaymentDisplayType.ONE_CLICK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.fragments.PaymentFragment$initDeviceId$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.paymentsui.fragments.PaymentFragment", f = "PaymentFragment.kt", i = {}, l = {216}, m = "initDeviceId", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PaymentFragment.this.initDeviceId(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.fragments.PaymentFragment$onReviewOrder$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.paymentsui.fragments.PaymentFragment$onReviewOrder$1", f = "PaymentFragment.kt", i = {0, 0}, l = {474}, m = "invokeSuspend", n = {"it", "$i$a$-let-PaymentFragment$onReviewOrder$1$1"}, s = {"L$0", "I$0"}, v = 1)
    static final class C00441 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        int label;

        C00441(Continuation<? super C00441> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentFragment.this.new C00441(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            PaymentCompactFragment paymentCompactFragment;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PaymentCompactFragment paymentCompactFragment2 = PaymentFragment.this.payCompactFrag;
                if (paymentCompactFragment2 != null) {
                    PaymentFragment paymentFragment = PaymentFragment.this;
                    paymentCompactFragment2.setCurrentState$dpay_ui_release(PaymentNavigationState.Review);
                    PaymentFragment.replaceFragment$default(paymentFragment, paymentCompactFragment2, false, 2, null);
                    this.L$0 = paymentCompactFragment2;
                    this.I$0 = 0;
                    this.label = 1;
                    if (kotlinx.coroutines.z0.b(200L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    paymentCompactFragment = paymentCompactFragment2;
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            paymentCompactFragment = (PaymentCompactFragment) this.L$0;
            ResultKt.throwOnFailure(obj);
            paymentCompactFragment.updateView(PaymentNavigationState.Review);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.fragments.PaymentFragment$preProcessCards$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<FraudParameter[], Unit> {
        AnonymousClass2(Object obj) {
            super(1, obj, PaymentFragment.class, "viewModelProcessCards", "viewModelProcessCards([Lcom/disney/wdpro/payments/models/FraudParameter;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((FraudParameter[]) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(FraudParameter[] fraudParameterArr) {
            Intrinsics.checkNotNullParameter(fraudParameterArr, "p0");
            ((PaymentFragment) ((CallableReference) this).receiver).viewModelProcessCards(fraudParameterArr);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.fragments.PaymentFragment$processCards$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.paymentsui.fragments.PaymentFragment$processCards$1", f = "PaymentFragment.kt", i = {}, l = {345}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00451 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ FraudParameter[] $additionalParameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00451(FraudParameter[] fraudParameterArr, Continuation<? super C00451> continuation) {
            super(2, continuation);
            this.$additionalParameters = fraudParameterArr;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentFragment.this.new C00451(this.$additionalParameters, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PaymentFragment paymentFragment = PaymentFragment.this;
                FraudParameter[] fraudParameterArr = this.$additionalParameters;
                FraudParameter[] fraudParameterArr2 = (FraudParameter[]) Arrays.copyOf(fraudParameterArr, fraudParameterArr.length);
                this.label = 1;
                if (paymentFragment.preProcessCards(fraudParameterArr2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final rm.m get_binding() {
        return this._binding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object initDeviceId(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        CardValidator cardValidator;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            CardValidator cardValidator2 = CardValidator.INSTANCE;
            DpayDeviceIdHelper.Companion companion = DpayDeviceIdHelper.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            PaymentViewModel paymentViewModel = this.viewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            }
            anonymousClass1.L$0 = cardValidator2;
            anonymousClass1.label = 1;
            Object objNewInstance = companion.newInstance(contextRequireContext, paymentViewModel, anonymousClass1);
            if (objNewInstance == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objNewInstance;
            cardValidator = cardValidator2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cardValidator = (CardValidator) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        cardValidator.setDIdHelper((DpayDeviceIdHelper) obj);
        return Unit.INSTANCE;
    }

    private final void launchAddEditCreditCompactFragment(DisplayCard displayCard) {
        AddEditCreditCompactFragment addEditCreditCompactFragmentNewInstance$default = AddEditCreditCompactFragment.Companion.newInstance$default(AddEditCreditCompactFragment.INSTANCE, displayCard, null, null, 6, null);
        this.creditCompactFrag = addEditCreditCompactFragmentNewInstance$default;
        if (addEditCreditCompactFragmentNewInstance$default != null) {
            replaceFragment$default(this, addEditCreditCompactFragmentNewInstance$default, false, 2, null);
        }
    }

    static /* synthetic */ void launchAddEditCreditCompactFragment$default(PaymentFragment paymentFragment, DisplayCard displayCard, int i, Object obj) {
        if ((i & 1) != 0) {
            displayCard = null;
        }
        paymentFragment.launchAddEditCreditCompactFragment(displayCard);
    }

    private final void loadAddEditAddressCompactFragment(Address address) {
        replaceFragment$default(this, AddEditAddressCompactFragment.INSTANCE.newInstance(address), false, 2, null);
    }

    private final void loadSession() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("token");
            if (string != null) {
                this.sessionToken = string;
            }
            String string2 = arguments.getString("clientId");
            if (string2 != null) {
                this.clientId = string2;
            }
            String string3 = arguments.getString("authToken");
            if (string3 != null) {
                this.authToken = string3;
            }
            String string4 = arguments.getString("hmacToken");
            if (string4 != null) {
                this.hmac = string4;
            }
            this.useLoader = arguments.getBoolean("useLoader");
            this.displayAsNested = arguments.getBoolean("displayAsNested");
            Serializable serializable = arguments.getSerializable(PaymentsConstants.DISPLAY_STYLE);
            if (serializable != null) {
                Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.constants.PaymentDisplayType");
                this.displayStyle = (PaymentDisplayType) serializable;
            }
            this.displayFormOnly = arguments.getBoolean("displayFormOnly");
            String string5 = arguments.getString("hmacVersion");
            if (string5 != null) {
                this.hmacVersion = string5;
            }
            this.retainData = arguments.getBoolean("shouldRetainData");
            Serializable serializable2 = arguments.getSerializable(PaymentsConstants.CLIENT_INTERFACE);
            if (serializable2 != null) {
                Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type java.lang.Class<com.disney.wdpro.paymentsui.service.DpayAnalyticsService>");
                this.analyticsService = (Class) serializable2;
            }
        }
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final PaymentFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        return INSTANCE.newInstance(str, str2, str3, str4);
    }

    private final void observeWalletRefresh() {
        if (this.displayStyle == PaymentDisplayType.SHOP_DISNEY) {
            if (this.payCompactFrag != null) {
                navigateToWalletFragmentAndCleanStack();
            }
        } else {
            PaymentCheckoutFragment paymentCheckoutFragment = this.payFrag;
            if (paymentCheckoutFragment != null) {
                paymentCheckoutFragment.openWallet$dpay_ui_release(!CardValidator.INSTANCE.getWalletLookupError());
            }
        }
    }

    private final void popBackStack() {
        getChildFragmentManager().h1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object preProcessCards(FraudParameter[] fraudParameterArr, Continuation<? super Unit> continuation) {
        CardValidator cardValidator = CardValidator.INSTANCE;
        androidx.lifecycle.x xVarA = androidx.lifecycle.f0.a(this);
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        Object objProvideDeviceInfo = cardValidator.provideDeviceInfo(xVarA, paymentViewModel.getSessionToken(), new AnonymousClass2(this), (FraudParameter[]) Arrays.copyOf(fraudParameterArr, fraudParameterArr.length), continuation);
        return objProvideDeviceInfo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objProvideDeviceInfo : Unit.INSTANCE;
    }

    public static /* synthetic */ void reloadSession$default(PaymentFragment paymentFragment, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 16) != 0) {
            str5 = "1";
        }
        paymentFragment.reloadSession(str, str2, str3, str4, str5);
    }

    private final <T extends Fragment> void replaceFragment(T fragment, boolean addToBackStack) {
        androidx.fragment.app.n0 n0VarR = getChildFragmentManager().r();
        n0VarR.w(com.disney.wdpro.f.payment_checkout_fragment, fragment, fragment.getClass().getSimpleName());
        if (addToBackStack) {
            n0VarR.i(fragment.getClass().getSimpleName());
        }
        n0VarR.k();
    }

    static /* synthetic */ void replaceFragment$default(PaymentFragment paymentFragment, Fragment fragment, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        paymentFragment.replaceFragment(fragment, z);
    }

    private final <T extends Fragment> void replaceFragmentAndCleanBackStack(T fragment, boolean addToBackStack) {
        int iX0 = getChildFragmentManager().x0();
        for (int i = 0; i < iX0; i++) {
            getChildFragmentManager().h1();
        }
        replaceFragment(fragment, addToBackStack);
    }

    static /* synthetic */ void replaceFragmentAndCleanBackStack$default(PaymentFragment paymentFragment, Fragment fragment, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        paymentFragment.replaceFragmentAndCleanBackStack(fragment, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sessionNeedsExtending() {
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.sessionNeedsExtending();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    private final View setupView(LayoutInflater inflater, ViewGroup container) throws NoWhenBranchMatchedException {
        String str;
        String str2;
        String str3;
        String str4;
        PaymentViewModel paymentViewModel;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        PaymentViewModel paymentViewModel2 = this.viewModel;
        PaymentViewModel paymentViewModel3 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel2 = null;
        }
        paymentViewModel2.getSessionTTL().observe(requireActivity(), new PaymentFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.c8
            public final Object invoke(Object obj) {
                return PaymentFragment.setupView$lambda$0(this.a, (Double) obj);
            }
        }));
        PaymentViewModel paymentViewModel4 = this.viewModel;
        if (paymentViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel4 = null;
        }
        paymentViewModel4.getCompactReloadError().observe(getViewLifecycleOwner(), new EventObserver(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.d8
            public final Object invoke(Object obj) {
                return PaymentFragment.setupView$lambda$1(this.a, (Throwable) obj);
            }
        }));
        PaymentViewModel paymentViewModel5 = this.viewModel;
        if (paymentViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel5 = null;
        }
        paymentViewModel5.getCompactReload().observe(getViewLifecycleOwner(), new EventObserver(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.e8
            public final Object invoke(Object obj) {
                return PaymentFragment.setupView$lambda$2(this.a, ((Boolean) obj).booleanValue());
            }
        }));
        this._binding = rm.m.c(inflater, container, false);
        rm.m mVar = get_binding();
        this.rootView = mVar != null ? mVar.b() : null;
        PaymentViewModel paymentViewModel6 = this.viewModel;
        if (paymentViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel6 = null;
        }
        paymentViewModel6.setDisplayStyle(this.displayStyle);
        int i = WhenMappings.$EnumSwitchMapping$0[this.displayStyle.ordinal()];
        boolean z = true;
        char c = 1;
        if (i != 1) {
            if (i == 2) {
                PaymentCompactFragment.Companion companion = PaymentCompactFragment.INSTANCE;
                String str17 = this.sessionToken;
                if (str17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sessionToken");
                    str9 = null;
                } else {
                    str9 = str17;
                }
                String str18 = this.clientId;
                if (str18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clientId");
                    str10 = null;
                } else {
                    str10 = str18;
                }
                String str19 = this.authToken;
                if (str19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("authToken");
                    str11 = null;
                } else {
                    str11 = str19;
                }
                String str20 = this.hmac;
                if (str20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hmac");
                    str12 = null;
                } else {
                    str12 = str20;
                }
                PaymentCompactFragment paymentCompactFragmentNewInstance = companion.newInstance(str9, str10, str11, str12, this.useLoader, this.displayAsNested, this.displayStyle, this.hmacVersion);
                replaceFragment$default(this, paymentCompactFragmentNewInstance, false, 2, null);
                this.payCompactFrag = paymentCompactFragmentNewInstance;
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                PaymentOneClickFragment.Companion companion2 = PaymentOneClickFragment.INSTANCE;
                String str21 = this.sessionToken;
                if (str21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sessionToken");
                    str13 = null;
                } else {
                    str13 = str21;
                }
                String str22 = this.clientId;
                if (str22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clientId");
                    str14 = null;
                } else {
                    str14 = str22;
                }
                String str23 = this.authToken;
                if (str23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("authToken");
                    str15 = null;
                } else {
                    str15 = str23;
                }
                String str24 = this.hmac;
                if (str24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hmac");
                    str16 = null;
                } else {
                    str16 = str24;
                }
                PaymentOneClickFragment paymentOneClickFragmentNewInstance = companion2.newInstance(str13, str14, str15, str16, this.useLoader, true, this.displayStyle, this.hmacVersion);
                replaceFragment$default(this, paymentOneClickFragmentNewInstance, false, 2, null);
                this.oneClickFrag = paymentOneClickFragmentNewInstance;
            }
        } else if (this.displayFormOnly) {
            AddEditCreditCardFragment addEditCreditCardFragment = new AddEditCreditCardFragment(objArr2 == true ? 1 : 0, z, c == true ? 1 : 0, objArr == true ? 1 : 0);
            addEditCreditCardFragment.loadData(null, requireActivity());
            replaceFragment$default(this, addEditCreditCardFragment, false, 2, null);
            this.creditFrag = addEditCreditCardFragment;
            PaymentViewModel paymentViewModel7 = this.viewModel;
            if (paymentViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            } else {
                paymentViewModel = paymentViewModel7;
            }
            String str25 = this.sessionToken;
            if (str25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sessionToken");
                str5 = null;
            } else {
                str5 = str25;
            }
            String str26 = this.clientId;
            if (str26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clientId");
                str6 = null;
            } else {
                str6 = str26;
            }
            String str27 = this.authToken;
            if (str27 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("authToken");
                str7 = null;
            } else {
                str7 = str27;
            }
            String str28 = this.hmac;
            if (str28 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hmac");
                str8 = null;
            } else {
                str8 = str28;
            }
            paymentViewModel.loadSession(str5, str6, str7, str8, this.hmacVersion);
        } else {
            PaymentCheckoutFragment.Companion companion3 = PaymentCheckoutFragment.INSTANCE;
            String str29 = this.sessionToken;
            if (str29 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sessionToken");
                str = null;
            } else {
                str = str29;
            }
            String str30 = this.clientId;
            if (str30 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clientId");
                str2 = null;
            } else {
                str2 = str30;
            }
            String str31 = this.authToken;
            if (str31 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("authToken");
                str3 = null;
            } else {
                str3 = str31;
            }
            String str32 = this.hmac;
            if (str32 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hmac");
                str4 = null;
            } else {
                str4 = str32;
            }
            PaymentCheckoutFragment paymentCheckoutFragmentNewInstance = companion3.newInstance(str, str2, str3, str4, this.useLoader, this.displayAsNested, this.displayStyle, this.hmacVersion, this.analyticsService);
            replaceFragment$default(this, paymentCheckoutFragmentNewInstance, false, 2, null);
            this.payFrag = paymentCheckoutFragmentNewInstance;
        }
        PaymentViewModel paymentViewModel8 = this.viewModel;
        if (paymentViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paymentViewModel3 = paymentViewModel8;
        }
        androidx.lifecycle.r0<Session> session = paymentViewModel3.getSession();
        if (session != null) {
            session.observe(getViewLifecycleOwner(), new PaymentFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.f8
                public final Object invoke(Object obj) {
                    return PaymentFragment.setupView$lambda$7(this.a, (Session) obj);
                }
            }));
        }
        return this.rootView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupView$lambda$0(PaymentFragment paymentFragment, Double d) {
        OnPaymentReadyListener onPaymentReadyListener = paymentFragment.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        Intrinsics.checkNotNull(d);
        onPaymentReadyListener.onTimerStarted(d.doubleValue());
        paymentFragment.startSessionTimer(d.doubleValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupView$lambda$1(PaymentFragment paymentFragment, Throwable th) {
        Intrinsics.checkNotNullParameter(th, "it");
        CardValidator.INSTANCE.setWalletLookupError(true);
        paymentFragment.observeWalletRefresh();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupView$lambda$2(PaymentFragment paymentFragment, boolean z) {
        if (z) {
            paymentFragment.observeWalletRefresh();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupView$lambda$7(PaymentFragment paymentFragment, Session session) {
        CardValidator cardValidator = CardValidator.INSTANCE;
        cardValidator.setStartTime(System.currentTimeMillis());
        PaymentViewModel paymentViewModel = paymentFragment.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.getSessionLoaded() && cardValidator.getFinancialSettingsHelper().isDeviceIDEnabled()) {
            kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(paymentFragment), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new PaymentFragment$setupView$8$1(paymentFragment, null), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    private final void startSessionTimer(double sessionLength) {
        double d = sessionLength * ((double) 60000);
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        new Timer().schedule(new TimerTask() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentFragment$startSessionTimer$$inlined$schedule$1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                this.this$0.sessionNeedsExtending();
            }
        }, (long) (d - paymentViewModel.getAlertTimeInMs()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void viewModelProcessCards(FraudParameter[] newParameters) {
        CardValidator cardValidator = CardValidator.INSTANCE;
        cardValidator.setTtp(System.currentTimeMillis() - cardValidator.getStartTime());
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        paymentViewModel.processCards(Long.valueOf(cardValidator.getTtp()), (FraudParameter[]) Arrays.copyOf(newParameters, newParameters.length));
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener
    public void addNewAddressOrEdit(@Nullable Address address) {
        loadAddEditAddressCompactFragment(address);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment.GiftCardEventListener, com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment.RewardsCardEventListener
    public void addStoredValueEvent(@Nullable DisplayCard card) {
        PaymentCompactFragment paymentCompactFragment = this.payCompactFrag;
        if (paymentCompactFragment != null) {
            replaceFragmentAndCleanBackStack$default(this, paymentCompactFragment, false, 2, null);
            if (card != null) {
                paymentCompactFragment.updateView(card);
            }
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener
    public void canUseNavLink(boolean isAvailable, @Nullable CardTypeEnum cardTypeToPreSelect) {
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.canUseNavLink(isAvailable, cardTypeToPreSelect);
    }

    public final void clearDataAbandonOrder() {
        this.retainData = false;
        getViewModelFactory().clearViewModel();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener
    public void doublePopBack() {
        popBackStack();
        popBackStack();
    }

    public final void extendSessionTTL(@Nullable Integer minutes) {
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        paymentViewModel.extendSessionTTL(minutes);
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

    public final void isReadyToPay() {
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        paymentViewModel.isReadyToPay();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentOptionsFragment.PaymentOptionsNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment.OnPaymentDetailsNavigationListener, com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void isViewCompact(boolean compact) {
        this.isCurrentlyCompact = compact;
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.isViewCompact(compact);
    }

    public final void launchCardIo() {
        AddEditCreditCompactFragment addEditCreditCompactFragment = this.creditCompactFrag;
        if (addEditCreditCompactFragment != null) {
            addEditCreditCompactFragment.launchCardIo();
        }
    }

    public final void launchGiftCardActivity() {
        PaymentCheckoutFragment paymentCheckoutFragment = this.payFrag;
        if (paymentCheckoutFragment != null) {
            CardTypeEnum cardTypeEnum = CardTypeEnum.GIFT_CARD;
            PaymentViewModel paymentViewModel = this.viewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            }
            paymentCheckoutFragment.openPreSelectedStoredValueCard$dpay_ui_release(cardTypeEnum, !PaymentViewModelKt.canAddMoreRewardsCards(paymentViewModel));
        }
    }

    public final void launchRewardsCardActivity() {
        PaymentCheckoutFragment paymentCheckoutFragment = this.payFrag;
        if (paymentCheckoutFragment != null) {
            CardTypeEnum cardTypeEnum = CardTypeEnum.REWARDS_CARD;
            PaymentViewModel paymentViewModel = this.viewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            }
            paymentCheckoutFragment.openPreSelectedStoredValueCard$dpay_ui_release(cardTypeEnum, !PaymentViewModelKt.canAddMoreGiftCards(paymentViewModel));
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentOptionsFragment.PaymentOptionsNavigationListener, com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void launchWalletConsentFlow() {
        PaymentDisplayType paymentDisplayType = this.displayStyle;
        if (paymentDisplayType == PaymentDisplayType.SHOP_DISNEY) {
            replaceFragment$default(this, WalletConsentFragment.INSTANCE.newInstance(paymentDisplayType, this.analyticsService), false, 2, null);
        } else {
            replaceFragmentAndCleanBackStack$default(this, WalletConsentFragment.INSTANCE.newInstance(paymentDisplayType, this.analyticsService), false, 2, null);
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener
    public void navigateBack() {
        popBackStack();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment.GiftCardEventListener, com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void navigateToAddBackupPayment(@NotNull DisplayCard pendingNewRewardsCard, @NotNull String title) {
        Intrinsics.checkNotNullParameter(pendingNewRewardsCard, "pendingNewRewardsCard");
        Intrinsics.checkNotNullParameter(title, "title");
        AddEditCreditCompactFragment addEditCreditCompactFragmentNewInstance$default = AddEditCreditCompactFragment.Companion.newInstance$default(AddEditCreditCompactFragment.INSTANCE, null, pendingNewRewardsCard, title, 1, null);
        this.creditCompactFrag = addEditCreditCompactFragmentNewInstance$default;
        if (addEditCreditCompactFragmentNewInstance$default != null) {
            replaceFragment$default(this, addEditCreditCompactFragmentNewInstance$default, false, 2, null);
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddressListCompactFragment.AddressListCompactNavigationListener
    public void navigateToAddEditAddress(@Nullable Address address) {
        loadAddEditAddressCompactFragment(address);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void navigateToAddRewardsCardFromWallet(@NotNull DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        Boolean bool = Boolean.FALSE;
        String rewardsCardIconUrl = CardHelperKt.getRewardsCardIconUrl();
        if (rewardsCardIconUrl == null) {
            rewardsCardIconUrl = "";
        }
        replaceFragment$default(this, new AddEditRewardsCardCompactFragment(bool, rewardsCardIconUrl, displayCard, AddEditSVCardCompactFragment.Flow.ADD_SAVED_CARD_TO_ORDER), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener
    public void navigateToAddressList() {
        replaceFragment$default(this, AddressListCompactFragment.INSTANCE.newInstance(), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void navigateToEditCardFromWallet(@NotNull DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        launchAddEditCreditCompactFragment(displayCard);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment.OnPaymentDetailsNavigationListener
    public void navigateToEditGiftCardFromPaymentDetails(@Nullable Boolean isSecRequired, @NotNull DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        String str = CardValidator.INSTANCE.getCardImages("m").get(PaymentsConstants.GC);
        if (str == null) {
            str = "";
        }
        replaceFragment$default(this, new AddEditGiftCardCompactFragment(isSecRequired, str, displayCard, AddEditSVCardCompactFragment.Flow.EDIT_FROM_PAYMENT_DETAILS), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void navigateToEditGiftCardFromWallet(@NotNull DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        Boolean bool = Boolean.FALSE;
        String giftCardIconUrl = CardHelperKt.getGiftCardIconUrl();
        if (giftCardIconUrl == null) {
            giftCardIconUrl = "";
        }
        replaceFragment$default(this, new AddEditGiftCardCompactFragment(bool, giftCardIconUrl, displayCard, AddEditSVCardCompactFragment.Flow.EDIT_FROM_WALLET), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment.OnPaymentDetailsNavigationListener
    public void navigateToEditRewardsCardFromPaymentDetails(@Nullable Boolean isSecRequired, @NotNull DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        String str = CardValidator.INSTANCE.getCardImages("m").get("REWARDS_CARD");
        if (str == null) {
            str = "";
        }
        replaceFragment$default(this, new AddEditRewardsCardCompactFragment(isSecRequired, str, displayCard, AddEditSVCardCompactFragment.Flow.EDIT_FROM_PAYMENT_DETAILS), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void navigateToEditRewardsCardFromWallet(@NotNull DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        Boolean bool = Boolean.FALSE;
        String rewardsCardIconUrl = CardHelperKt.getRewardsCardIconUrl();
        if (rewardsCardIconUrl == null) {
            rewardsCardIconUrl = "";
        }
        replaceFragment$default(this, new AddEditRewardsCardCompactFragment(bool, rewardsCardIconUrl, displayCard, AddEditSVCardCompactFragment.Flow.EDIT_FROM_WALLET), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment.GiftCardEventListener, com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment.RewardsCardEventListener
    public void navigateToPaymentCompactFromAddStoredValueCardAndCleanStack() {
        PaymentCompactFragment paymentCompactFragment = this.payCompactFrag;
        if (paymentCompactFragment != null) {
            paymentCompactFragment.updateView(PaymentNavigationState.UnReview);
            replaceFragmentAndCleanBackStack$default(this, paymentCompactFragment, false, 2, null);
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void navigateToPaymentCompactFromWalletAndCleanStack() {
        PaymentCompactFragment paymentCompactFragment = this.payCompactFrag;
        if (paymentCompactFragment != null) {
            paymentCompactFragment.updateView(PaymentNavigationState.UnReview);
            replaceFragmentAndCleanBackStack$default(this, paymentCompactFragment, false, 2, null);
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener
    public void navigateToPaymentOptionsFragment() {
        replaceFragmentAndCleanBackStack$default(this, PaymentOptionsFragment.INSTANCE.newInstance(false), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment.OnPaymentDetailsNavigationListener
    public void navigateToPaymentOptionsFromEmptyPaymentDetails() {
        replaceFragmentAndCleanBackStack$default(this, PaymentOptionsFragment.INSTANCE.newInstance(false), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment.OnPaymentDetailsNavigationListener
    public void navigateToPaymentOptionsFromPaymentDetails() {
        replaceFragment$default(this, PaymentOptionsFragment.INSTANCE.newInstance(false), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void navigateToPaymentOptionsFromWallet() {
        replaceFragment$default(this, PaymentOptionsFragment.INSTANCE.newInstance(true), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener
    public void navigateToSaveDvicFragment(boolean isEditMode, boolean isFromLanding) {
        replaceFragmentAndCleanBackStack$default(this, SaveDvicFragment.INSTANCE.newInstance(isEditMode, isFromLanding), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment.OnPaymentDetailsNavigationListener
    public void navigateToWalletFragment() {
        replaceFragment$default(this, WalletFragment.Companion.newInstance$default(WalletFragment.INSTANCE, null, null, null, 7, null), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment.OnPaymentDetailsNavigationListener, com.disney.wdpro.paymentsui.fragments.SaveDvicFragment.SaveDvicListener
    public void navigateToWalletFragmentAndCleanStack() {
        replaceFragmentAndCleanBackStack$default(this, WalletFragment.Companion.newInstance$default(WalletFragment.INSTANCE, null, null, null, 7, null), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment.GiftCardEventListener, com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment.RewardsCardEventListener
    public void navigateToWalletFromAddStoredValueCardCard(@NotNull DisplayCard pendingNewRewardsCard, @NotNull String title, @NotNull String walletHeader) {
        Intrinsics.checkNotNullParameter(pendingNewRewardsCard, "pendingNewRewardsCard");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(walletHeader, "walletHeader");
        replaceFragment$default(this, WalletFragment.INSTANCE.newInstance(pendingNewRewardsCard, title, walletHeader), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.StoredValueFragment.OnPaymentAddEditStoredValueNavigationListener
    public void onAddStoredValueCard(@Nullable DisplayCard displayCard) {
        PaymentCheckoutFragment paymentCheckoutFragment;
        popBackStack();
        if (displayCard == null || (paymentCheckoutFragment = this.payFrag) == null) {
            return;
        }
        PaymentCheckoutFragment.updateView$default(paymentCheckoutFragment, displayCard, false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment.GiftCardEventListener, com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment.RewardsCardEventListener
    public void onAppliedAmountChange(@NotNull DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.onAppliedAmountChange(card);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof OnPaymentReadyListener) {
            this.onPaymentReadyListener = (OnPaymentReadyListener) context;
            return;
        }
        throw new RuntimeException(context + " must implement onPaymentReadyListener");
    }

    public final boolean onBackPressed() {
        boolean z = getChildFragmentManager().x0() > 1 && !this.isCurrentlyCompact;
        if (z) {
            List listE0 = getChildFragmentManager().E0();
            Intrinsics.checkNotNullExpressionValue(listE0, "getFragments(...)");
            OnBackPressedListener onBackPressedListener = (Fragment) CollectionsKt.firstOrNull(listE0);
            OnBackPressedListener onBackPressedListener2 = onBackPressedListener instanceof OnBackPressedListener ? onBackPressedListener : null;
            if (onBackPressedListener2 != null && onBackPressedListener2.onBackPressed()) {
                return z;
            }
            getChildFragmentManager().l1();
        }
        return z;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener
    public void onCameraRequest() {
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.onCameraRequest();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentOneClickFragment.OnPaymentOneClickListener
    public void onCanModifyAmount(boolean ready) {
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.onCanModifyAmount(ready);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener
    public void onCardsProcessed(boolean processed, @Nullable ProcessedCards cards, @Nullable Throwable error, boolean canRetry) {
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.onCardsProcessed(processed, cards, error, canRetry);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener
    public void onCardsRemoved(@NotNull DisplayCard removed) {
        Intrinsics.checkNotNullParameter(removed, "removed");
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        String cardToken = removed.getDetails().getCardToken();
        Intrinsics.checkNotNullExpressionValue(cardToken, "getCardToken(...)");
        paymentViewModel.removeWalletCard$dpay_ui_release(cardToken);
        navigateBack();
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.viewModel = (PaymentViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(PaymentViewModel.class);
        loadSession();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super/*androidx.fragment.app.Fragment*/.onCreateView(inflater, container, savedInstanceState);
        return setupView(inflater, container);
    }

    public void onDestroy() {
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        if (this.retainData) {
            return;
        }
        getViewModelFactory().clearViewModel();
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // com.disney.wdpro.paymentsui.utils.DpayListener
    public void onError(@NotNull String title, @NotNull String subtitle, @Nullable Throwable error) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        OnPaymentReadyListener onPaymentReadyListener2 = null;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.onLoading(false);
        OnPaymentReadyListener onPaymentReadyListener3 = this.onPaymentReadyListener;
        if (onPaymentReadyListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
        } else {
            onPaymentReadyListener2 = onPaymentReadyListener3;
        }
        onPaymentReadyListener2.onError(title, subtitle, error);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener
    public void onLaunchCreditFragmentFromCheckOut(@NotNull Session session, @Nullable DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(session, PaymentsConstants.EXTRA_SESSION);
        AddEditCreditCardFragment addEditCreditCardFragment = new AddEditCreditCardFragment(session, false, 2, null);
        addEditCreditCardFragment.loadData(displayCard, getActivity());
        replaceFragment$default(this, addEditCreditCardFragment, false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment.OnPaymentDetailsNavigationListener
    public void onLaunchCreditFragmentFromCompact(@NotNull Session session, @Nullable DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(session, PaymentsConstants.EXTRA_SESSION);
        launchAddEditCreditCompactFragment(displayCard);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentOptionsFragment.PaymentOptionsNavigationListener
    public void onLaunchCreditFragmentFromPaymentOptions(@NotNull Session session, @Nullable DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(session, PaymentsConstants.EXTRA_SESSION);
        launchAddEditCreditCompactFragment(displayCard);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment.OnPaymentDetailsNavigationListener
    public void onLaunchEditDvicFragmentFromDetails() {
        replaceFragment(SaveDvicFragment.INSTANCE.newInstance(true, false, true), true);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void onLaunchEditDvicFragmentFromWallet() {
        replaceFragment(SaveDvicFragment.INSTANCE.newInstance(true, false, false), true);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentOptionsFragment.PaymentOptionsNavigationListener
    public void onLaunchGiftFragmentFromPaymentOptions(@Nullable Boolean isSecRequired, @Nullable DisplayCard displayCard) {
        String str = CardValidator.INSTANCE.getCardImages("m").get(PaymentsConstants.GC);
        if (str == null) {
            str = "";
        }
        replaceFragment$default(this, new AddEditGiftCardCompactFragment(isSecRequired, str, null, AddEditSVCardCompactFragment.Flow.ADD_NEW_CARD_TO_ORDER, 4, null), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentOptionsFragment.PaymentOptionsNavigationListener, com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void onLaunchPaymentDetails() {
        replaceFragmentAndCleanBackStack$default(this, new PaymentDetailsFragment(), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentOptionsFragment.PaymentOptionsNavigationListener
    public void onLaunchRewardsFragmentFromPaymentOptions(@Nullable Boolean isSecRequired, @Nullable DisplayCard displayCard) {
        String str = CardValidator.INSTANCE.getCardImages("m").get("REWARDS_CARD");
        if (str == null) {
            str = "";
        }
        replaceFragment$default(this, new AddEditRewardsCardCompactFragment(isSecRequired, str, null, null, 12, null), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener
    public void onLaunchStoredValueFragment(@NotNull Map<String, String> images) {
        Intrinsics.checkNotNullParameter(images, "images");
        String str = images.get(PaymentsConstants.GC);
        if (str == null) {
            str = "";
        }
        String str2 = images.get("REWARDS_CARD");
        replaceFragment$default(this, new StoredValueFragment(str, str2 != null ? str2 : "", true, this.analyticsService), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.WalletConsentFragment.OnWalletConsentNavigationListener
    public void onLaunchWalletMergeCompleted() {
        PaymentCheckoutFragment paymentCheckoutFragment = this.payFrag;
        if (paymentCheckoutFragment != null) {
            replaceFragment(paymentCheckoutFragment, false);
        }
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        paymentViewModel.refreshWalletCardsList();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener, com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment.GiftCardEventListener, com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment.RewardsCardEventListener
    public void onLoading(boolean loading) {
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.onLoading(loading);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentOneClickFragment.OnPaymentOneClickListener
    public void onOneClickPaymentEvent(@NotNull DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.onOneClickPaymentEvent(card);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener
    public void onOverrideCreditCompact(@Nullable DisplayCard displayCard) {
        PaymentCompactFragment paymentCompactFragment = this.payCompactFrag;
        if (paymentCompactFragment != null) {
            replaceFragmentAndCleanBackStack$default(this, paymentCompactFragment, false, 2, null);
            if (displayCard != null) {
                paymentCompactFragment.replaceCreditCard(displayCard);
            }
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener
    public void onReadyToProcess(boolean ready, @Nullable List<BasicCardDetails> cards) {
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.onReadyToProcess(ready, cards);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.WalletConsentFragment.OnWalletConsentNavigationListener
    public void onRejectConsent() {
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        paymentViewModel.deleteWalletCards();
        if (this.displayStyle == PaymentDisplayType.SHOP_DISNEY) {
            popBackStack();
            return;
        }
        PaymentCheckoutFragment paymentCheckoutFragment = this.payFrag;
        if (paymentCheckoutFragment != null) {
            replaceFragment(paymentCheckoutFragment, false);
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment.OnPaymentDetailsNavigationListener
    public void onReviewOrder() {
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00441(null), 3, (Object) null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment.OnPaymentAddNewAddressNavigationListener
    public void onSaveAddress() {
        popBackStack();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener
    public void onSaveCreditCard(@Nullable DisplayCard displayCard) {
        PaymentCheckoutFragment paymentCheckoutFragment;
        getChildFragmentManager().h1();
        if (displayCard == null || (paymentCheckoutFragment = this.payFrag) == null) {
            return;
        }
        PaymentCheckoutFragment.updateView$default(paymentCheckoutFragment, displayCard, false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener, com.disney.wdpro.paymentsui.fragments.SaveDvicFragment.SaveDvicListener
    public void onSaveCreditCompact(@Nullable DisplayCard displayCard) {
        PaymentCompactFragment paymentCompactFragment = this.payCompactFrag;
        if (paymentCompactFragment != null) {
            replaceFragmentAndCleanBackStack$default(this, paymentCompactFragment, false, 2, null);
            if (displayCard != null) {
                paymentCompactFragment.updateView(displayCard);
            }
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.StoredValueFragment.OnPaymentAddEditStoredValueNavigationListener
    public void onScannerTimeout(boolean showWarning) {
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener
    public void onSessionLoaded(boolean loaded, @Nullable Throwable error) {
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.onSessionLoaded(loaded, error);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.StoredValueFragment.OnPaymentAddEditStoredValueNavigationListener
    public void onShowWarningDialog(boolean shouldDisplay) {
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment.OnPaymentDetailsNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentOneClickFragment.OnPaymentOneClickListener, com.disney.wdpro.paymentsui.fragments.WalletConsentFragment.OnWalletConsentNavigationListener
    public void onUserEvent(@NotNull PaymentsAnalyticsEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.onUserEvent(event);
    }

    public final void processCards(@NotNull FraudParameter... additionalParameters) {
        Intrinsics.checkNotNullParameter(additionalParameters, "additionalParameters");
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.onLoading(true);
        if (CardValidator.INSTANCE.getFinancialSettingsHelper().isDeviceIDEnabled()) {
            kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00451(additionalParameters, null), 3, (Object) null);
        } else {
            viewModelProcessCards(additionalParameters);
        }
    }

    public final void reloadSession(@NotNull String token, @NotNull String paymentClient, @NotNull String authToken, @NotNull String hmac, @NotNull String hmacVersion) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(paymentClient, "paymentClient");
        Intrinsics.checkNotNullParameter(authToken, "authToken");
        Intrinsics.checkNotNullParameter(hmac, "hmac");
        Intrinsics.checkNotNullParameter(hmacVersion, "hmacVersion");
        if (this.displayStyle == PaymentDisplayType.SHOP_DISNEY) {
            PaymentCompactFragment paymentCompactFragment = this.payCompactFrag;
            if (paymentCompactFragment != null) {
                paymentCompactFragment.reloadSession(token, paymentClient, authToken, hmac, hmacVersion);
                return;
            }
            return;
        }
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        paymentViewModel.loadSession(token, paymentClient, authToken, hmac, hmacVersion);
    }

    public final void retainDataSingleReload() {
        this.retainData = true;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener
    public void scrollToInputField(int height) {
        FrameLayout frameLayout;
        rm.m mVar = get_binding();
        if (mVar == null || (frameLayout = mVar.paymentCheckoutFragment) == null) {
            return;
        }
        frameLayout.scrollTo(0, height);
    }

    public final void setViewModelFactory(@NotNull PaymentViewModelFactory paymentViewModelFactory) {
        Intrinsics.checkNotNullParameter(paymentViewModelFactory, "<set-?>");
        this.viewModelFactory = paymentViewModelFactory;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener
    public void trackAction(@NotNull PaymentsAnalyticsEvent event, @NotNull Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.trackAction(event, contextMap);
    }

    public final void unReview() {
        PaymentCompactFragment paymentCompactFragment = this.payCompactFrag;
        if (paymentCompactFragment != null) {
            paymentCompactFragment.unReview$dpay_ui_release();
        }
    }

    public final void updateAddress(@NotNull Address newAddress) {
        Intrinsics.checkNotNullParameter(newAddress, "newAddress");
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        paymentViewModel.updateAddress(newAddress);
    }

    public final void updateAuthz(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        PaymentCompactFragment paymentCompactFragment = this.payCompactFrag;
        if (paymentCompactFragment != null) {
            paymentCompactFragment.updateAuthzToken(token);
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener, com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment.OnPaymentAddNewAddressNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentOptionsFragment.PaymentOptionsNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment.OnPaymentDetailsNavigationListener, com.disney.wdpro.paymentsui.fragments.AddressListCompactFragment.AddressListCompactNavigationListener, com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment.GiftCardEventListener, com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void updatePaymentHeader(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.updatePaymentHeader(title);
    }

    public final void updatePrice(double price) {
        if (this.displayStyle != PaymentDisplayType.SHOP_DISNEY) {
            PaymentCheckoutFragment paymentCheckoutFragment = this.payFrag;
            if (paymentCheckoutFragment != null) {
                paymentCheckoutFragment.updatePrice(price);
                return;
            }
            return;
        }
        PaymentCompactFragment paymentCompactFragment = this.payCompactFrag;
        if (paymentCompactFragment != null) {
            paymentCompactFragment.updatePrice(price);
        }
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.displayErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_order_price_change"));
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final PaymentFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z) {
        return INSTANCE.newInstance(str, str2, str3, str4, z);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final PaymentFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, boolean z2) {
        return INSTANCE.newInstance(str, str2, str3, str4, z, z2);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final PaymentFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, boolean z2, @NotNull PaymentDisplayType paymentDisplayType) {
        return INSTANCE.newInstance(str, str2, str3, str4, z, z2, paymentDisplayType);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final PaymentFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, boolean z2, @NotNull PaymentDisplayType paymentDisplayType, boolean z3) {
        return INSTANCE.newInstance(str, str2, str3, str4, z, z2, paymentDisplayType, z3);
    }

    public final void updatePrice(int price) {
        if (this.displayStyle == PaymentDisplayType.SHOP_DISNEY) {
            PaymentCompactFragment paymentCompactFragment = this.payCompactFrag;
            if (paymentCompactFragment != null) {
                paymentCompactFragment.updatePrice(price);
            }
            OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
            if (onPaymentReadyListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
                onPaymentReadyListener = null;
            }
            onPaymentReadyListener.displayErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_order_price_change"));
            return;
        }
        PaymentCheckoutFragment paymentCheckoutFragment = this.payFrag;
        if (paymentCheckoutFragment != null) {
            paymentCheckoutFragment.updatePrice(price);
        }
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final PaymentFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, boolean z2, @NotNull PaymentDisplayType paymentDisplayType, boolean z3, @NotNull String str5) {
        return INSTANCE.newInstance(str, str2, str3, str4, z, z2, paymentDisplayType, z3, str5);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final PaymentFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, boolean z2, @NotNull PaymentDisplayType paymentDisplayType, boolean z3, @NotNull String str5, @Nullable DpayAnalyticsService dpayAnalyticsService) {
        return INSTANCE.newInstance(str, str2, str3, str4, z, z2, paymentDisplayType, z3, str5, dpayAnalyticsService);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final PaymentFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, boolean z2, @NotNull PaymentDisplayType paymentDisplayType, boolean z3, @NotNull String str5, @Nullable DpayAnalyticsService dpayAnalyticsService, boolean z4) {
        return INSTANCE.newInstance(str, str2, str3, str4, z, z2, paymentDisplayType, z3, str5, dpayAnalyticsService, z4);
    }
}
