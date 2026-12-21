package com.disney.wdpro.paymentsui.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.payments.models.Address;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.paymentsui.constants.PaymentDisplayType;
import com.disney.wdpro.paymentsui.constants.PaymentNavigationState;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.di.PaymentsComponentProvider;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.service.DpayAnalyticsService;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.DpayDeviceIdHelper;
import com.disney.wdpro.paymentsui.utils.DpayListener;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: PaymentFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000°\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 Ø\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r2\u00020\u000e2\u00020\u000f:\u0004Ø\u0001Ù\u0001B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\u0019H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010!\u001a\u00020\u0019\"\b\b\u0000\u0010\u001d*\u00020\u001c2\u0006\u0010\u001e\u001a\u00028\u00002\b\b\u0002\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J+\u0010!\u001a\u00020\u0019\"\b\b\u0000\u0010\u001d*\u00020#2\u0006\u0010\u001e\u001a\u00028\u00002\b\b\u0002\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010$J+\u0010%\u001a\u00020\u0019\"\b\b\u0000\u0010\u001d*\u00020\u001c2\u0006\u0010\u001e\u001a\u00028\u00002\b\b\u0002\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b%\u0010\"J\u000f\u0010&\u001a\u00020\u0019H\u0002¢\u0006\u0004\b&\u0010\u0011J\u000f\u0010'\u001a\u00020\u0019H\u0002¢\u0006\u0004\b'\u0010\u0011J\u0017\u0010*\u001a\u00020\u00192\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0019H\u0002¢\u0006\u0004\b,\u0010\u0011J\u000f\u0010-\u001a\u00020\u0019H\u0002¢\u0006\u0004\b-\u0010\u0011J\u001b\u00100\u001a\u00020\u00192\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u00020\u00192\b\u00103\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u0019\u0010;\u001a\u00020\u00192\b\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0019H\u0016¢\u0006\u0004\b=\u0010\u0011J-\u0010>\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u00020\u00192\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0019H\u0016¢\u0006\u0004\bD\u0010\u0011J#\u0010G\u001a\u00020\u00192\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u0002060EH\u0016¢\u0006\u0004\bG\u0010HJ!\u0010K\u001a\u00020\u00192\u0006\u0010J\u001a\u00020I2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\bK\u0010LJ!\u0010M\u001a\u00020\u00192\u0006\u0010J\u001a\u00020I2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\bM\u0010LJ\u000f\u0010N\u001a\u00020\u0019H\u0016¢\u0006\u0004\bN\u0010\u0011J!\u0010O\u001a\u00020\u00192\u0006\u0010J\u001a\u00020I2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\bO\u0010LJ#\u0010Q\u001a\u00020\u00192\b\u0010P\u001a\u0004\u0018\u00010\u001f2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\bQ\u0010RJ#\u0010S\u001a\u00020\u00192\b\u0010P\u001a\u0004\u0018\u00010\u001f2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\bS\u0010RJ!\u0010T\u001a\u00020\u00192\b\u0010P\u001a\u0004\u0018\u00010\u001f2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\bT\u0010RJ!\u0010U\u001a\u00020\u00192\b\u0010P\u001a\u0004\u0018\u00010\u001f2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\bU\u0010RJ\u001f\u0010X\u001a\u00020\u00192\u0006\u0010V\u001a\u00020\u001f2\u0006\u0010W\u001a\u00020\u001fH\u0016¢\u0006\u0004\bX\u0010YJ\u0019\u0010Z\u001a\u00020\u00192\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\bZ\u00101J\u0019\u0010[\u001a\u00020\u00192\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b[\u00101J\u0019\u0010\\\u001a\u00020\u00192\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b\\\u00101J\u0019\u0010^\u001a\u00020\u00192\b\u0010]\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b^\u00101J\u001f\u0010a\u001a\u00020\u00192\u0006\u0010_\u001a\u00020.2\u0006\u0010`\u001a\u000206H\u0016¢\u0006\u0004\ba\u0010bJ'\u0010d\u001a\u00020\u00192\u0006\u0010_\u001a\u00020.2\u0006\u0010`\u001a\u0002062\u0006\u0010c\u001a\u000206H\u0016¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020\u0019H\u0016¢\u0006\u0004\bf\u0010\u0011J\u0019\u0010g\u001a\u00020\u00192\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\bg\u00101J\u0017\u0010i\u001a\u00020\u00192\u0006\u0010h\u001a\u00020\u001fH\u0016¢\u0006\u0004\bi\u0010jJ\u0017\u0010l\u001a\u00020\u00192\u0006\u0010k\u001a\u00020\u001fH\u0016¢\u0006\u0004\bl\u0010jJ\u0019\u0010m\u001a\u00020\u00192\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\bm\u00105J\u000f\u0010n\u001a\u00020\u0019H\u0016¢\u0006\u0004\bn\u0010\u0011J\u0019\u0010o\u001a\u00020\u00192\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\bo\u00105J\u000f\u0010p\u001a\u00020\u0019H\u0016¢\u0006\u0004\bp\u0010\u0011J\u000f\u0010q\u001a\u00020\u0019H\u0016¢\u0006\u0004\bq\u0010\u0011J\u000f\u0010r\u001a\u00020\u0019H\u0016¢\u0006\u0004\br\u0010\u0011J\u000f\u0010s\u001a\u00020\u0019H\u0016¢\u0006\u0004\bs\u0010\u0011J\u000f\u0010t\u001a\u00020\u0019H\u0016¢\u0006\u0004\bt\u0010\u0011J\u000f\u0010u\u001a\u00020\u0019H\u0016¢\u0006\u0004\bu\u0010\u0011J\u000f\u0010v\u001a\u00020\u0019H\u0016¢\u0006\u0004\bv\u0010\u0011J\u000f\u0010w\u001a\u00020\u0019H\u0016¢\u0006\u0004\bw\u0010\u0011J\u000f\u0010x\u001a\u00020\u0019H\u0016¢\u0006\u0004\bx\u0010\u0011J\u0017\u0010y\u001a\u00020\u00192\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\by\u00101J\u000f\u0010z\u001a\u00020\u0019H\u0016¢\u0006\u0004\bz\u0010\u0011J\u000f\u0010{\u001a\u00020\u0019H\u0016¢\u0006\u0004\b{\u0010\u0011J\u0017\u0010|\u001a\u00020\u00192\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b|\u00101J\u0017\u0010}\u001a\u00020\u00192\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b}\u00101J,\u0010\u0082\u0001\u001a\u00020\u00192\u0006\u0010~\u001a\u00020\u001f2\u0010\u0010\u0081\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0080\u0001\u0018\u00010\u007fH\u0016¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0019\u0010\u0084\u0001\u001a\u00020\u00192\u0006\u0010~\u001a\u00020\u001fH\u0016¢\u0006\u0005\b\u0084\u0001\u0010jJ\u0019\u0010\u0085\u0001\u001a\u00020\u00192\u0006\u0010]\u001a\u00020.H\u0016¢\u0006\u0005\b\u0085\u0001\u00101J'\u0010\u0089\u0001\u001a\u00020\u00192\u0007\u0010\u0086\u0001\u001a\u00020\u001f2\n\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u0001H\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J<\u0010\u008e\u0001\u001a\u00020\u00192\u0007\u0010\u008b\u0001\u001a\u00020\u001f2\n\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u008c\u00012\n\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u00012\u0007\u0010\u008d\u0001\u001a\u00020\u001fH\u0016¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u001a\u0010\u0091\u0001\u001a\u00020\u00192\u0007\u0010\u0090\u0001\u001a\u00020.H\u0016¢\u0006\u0005\b\u0091\u0001\u00101J'\u0010\u0095\u0001\u001a\u00020\u00192\u0007\u0010\u0092\u0001\u001a\u00020\u001f2\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0093\u0001H\u0016¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u001c\u0010\u0099\u0001\u001a\u00020\u00192\b\u0010\u0098\u0001\u001a\u00030\u0097\u0001H\u0016¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J1\u0010\u009c\u0001\u001a\u00020\u00192\b\u0010\u0098\u0001\u001a\u00030\u0097\u00012\u0013\u0010\u009b\u0001\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u0002060EH\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u001a\u0010\u009e\u0001\u001a\u00020\u00192\u0006\u0010`\u001a\u000206H\u0016¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u001a\u0010¡\u0001\u001a\u00020\u00192\u0007\u0010 \u0001\u001a\u00020\u001fH\u0016¢\u0006\u0005\b¡\u0001\u0010jJ/\u0010£\u0001\u001a\u00020\u00192\u0006\u0010`\u001a\u0002062\u0007\u0010¢\u0001\u001a\u0002062\n\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u0001H\u0016¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u001a\u0010¦\u0001\u001a\u00020\u00192\u0007\u0010¥\u0001\u001a\u00020\u001fH\u0016¢\u0006\u0005\b¦\u0001\u0010jJ\u0011\u0010§\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\b§\u0001\u0010\u0011J\u0019\u0010¨\u0001\u001a\u00020\u00192\u0006\u0010]\u001a\u00020.H\u0016¢\u0006\u0005\b¨\u0001\u00101R\u0019\u0010©\u0001\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u001a\u0010¬\u0001\u001a\u00030«\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R*\u0010¯\u0001\u001a\u00030®\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R\u0019\u0010µ\u0001\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u0019\u0010·\u0001\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b·\u0001\u0010¶\u0001R\u0019\u0010¸\u0001\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¸\u0001\u0010¶\u0001R\u0019\u0010¹\u0001\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¹\u0001\u0010¶\u0001R\u0019\u0010º\u0001\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010ª\u0001R\u0019\u0010»\u0001\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b»\u0001\u0010ª\u0001R\u0019\u0010¼\u0001\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010ª\u0001R\u0019\u0010½\u0001\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010¶\u0001R\u001b\u0010¾\u0001\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u001a\u0010Á\u0001\u001a\u00030À\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u001a\u0010Ä\u0001\u001a\u00030Ã\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R\u001c\u0010Ç\u0001\u001a\u0005\u0018\u00010Æ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R\u001c\u0010Ê\u0001\u001a\u0005\u0018\u00010É\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R\u001b\u0010Ì\u0001\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R\u001c\u0010Ï\u0001\u001a\u0005\u0018\u00010Î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R\u001c\u0010Ò\u0001\u001a\u0005\u0018\u00010Ñ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R#\u0010Ö\u0001\u001a\f\u0012\u0005\u0012\u00030Õ\u0001\u0018\u00010Ô\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006Ú\u0001"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment$OnPaymentCheckoutNavigationListener;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment$OnPaymentCheckoutNavigationListener;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$OnPaymentAddEditCreditNavigationListener;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment$OnPaymentAddEditCreditNavigationListener;", "Lcom/disney/wdpro/paymentsui/fragments/StoredValueFragment$OnPaymentAddEditStoredValueNavigationListener;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment$OnPaymentAddNewAddressNavigationListener;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentOptionsFragment$PaymentOptionsNavigationListener;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentDetailsFragment$OnPaymentDetailsNavigationListener;", "Lcom/disney/wdpro/paymentsui/fragments/AddressListCompactFragment$AddressListCompactNavigationListener;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardCompactFragment$GiftCardEventListener;", "Lcom/disney/wdpro/paymentsui/fragments/WalletFragment$WalletListener;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardCompactFragment$RewardsCardEventListener;", "Lcom/disney/wdpro/paymentsui/fragments/SaveDvicFragment$SaveDvicListener;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment$OnPaymentOneClickListener;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "setupView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Landroid/view/View;", "", "initDeviceId", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/fragment/app/Fragment;", "T", "fragment", "", "addToBackStack", "replaceFragment", "(Landroidx/fragment/app/Fragment;Z)V", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment;", "(Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment;Z)V", "replaceFragmentAndCleanBackStack", "popBackStack", "initRecapListeners", "", "sessionLength", "startSessionTimer", "(D)V", "sessionNeedsExtending", "loadSession", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "displayCard", "launchAddEditCreditCompactFragment", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "Lcom/disney/wdpro/payments/models/Address;", "address", "loadAddEditAddressCompactFragment", "(Lcom/disney/wdpro/payments/models/Address;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "navigateBack", "", "images", "onLaunchStoredValueFragment", "(Ljava/util/Map;)V", "Lcom/disney/wdpro/payments/models/Session;", "session", "onLaunchCreditFragmentFromCheckOut", "(Lcom/disney/wdpro/payments/models/Session;Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "onLaunchCreditFragmentFromCompact", "onReviewOrder", "onLaunchCreditFragmentFromPaymentOptions", "isSecRequired", "onLaunchRewardsFragmentFromPaymentOptions", "(Ljava/lang/Boolean;Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "onLaunchGiftFragmentFromPaymentOptions", "navigateToEditGiftCardFromPaymentDetails", "navigateToEditRewardsCardFromPaymentDetails", "isEditMode", "isFromLanding", "navigateToSaveDvicFragment", "(ZZ)V", "onSaveCreditCard", "onOverrideCreditCompact", "onSaveCreditCompact", "card", "addStoredValueEvent", "pendingNewRewardsCard", "title", "navigateToAddBackupPayment", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Ljava/lang/String;)V", "walletHeader", "navigateToWalletFromAddRewardsCard", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Ljava/lang/String;Ljava/lang/String;)V", "navigateToPaymentCompactFromAddRewardsCardAndCleanStack", "onAddStoredValueCard", "shouldDisplay", "onShowWarningDialog", "(Z)V", "showWarning", "onScannerTimeout", "addNewAddressOrEdit", "navigateToAddressList", "navigateToAddEditAddress", "onLaunchPaymentDetails", "onSaveAddress", "navigateToWalletFragmentAndCleanStack", "navigateToWalletFragment", "onLaunchEditDvicFragmentFromWallet", "onLaunchEditDvicFragmentFromDetails", "navigateToPaymentOptionsFromPaymentDetails", "navigateToPaymentOptionsFromEmptyPaymentDetails", "navigateToPaymentOptionsFragment", "navigateToEditCardFromWallet", "navigateToPaymentOptionsFromWallet", "navigateToPaymentCompactFromWalletAndCleanStack", "navigateToAddRewardsCardFromWallet", "navigateToEditRewardsCardFromWallet", "ready", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "cards", "onReadyToProcess", "(ZLjava/util/List;)V", "onCanModifyAmount", "onAppliedAmountChange", "loaded", "", "error", "onSessionLoaded", "(ZLjava/lang/Throwable;)V", "processed", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "canRetry", "onCardsProcessed", "(ZLcom/disney/wdpro/payments/models/ProcessedCards;Ljava/lang/Throwable;Z)V", "removed", "onCardsRemoved", "isAvailable", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "cardTypeToPreSelect", "canUseNavLink", "(ZLcom/disney/wdpro/payments/models/enums/CardTypeEnum;)V", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "event", "onUserEvent", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;)V", "contextMap", "trackAction", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Ljava/util/Map;)V", "updatePaymentHeader", "(Ljava/lang/String;)V", "loading", "onLoading", "subtitle", "onError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "compact", "isViewCompact", "onCameraRequest", "onOneClickPaymentEvent", "retainData", "Z", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "viewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "viewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "sessionToken", "Ljava/lang/String;", "clientId", "authToken", "hmac", "useLoader", "displayAsNested", "displayFormOnly", "hmacVersion", "rootView", "Landroid/view/View;", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "displayStyle", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$OnPaymentReadyListener;", "onPaymentReadyListener", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$OnPaymentReadyListener;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment;", "payFrag", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment;", "payCompactFrag", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment;", "creditCompactFrag", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment;", "creditFrag", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment;", "oneClickFrag", "Lcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment;", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "analyticsService", "Ljava/lang/Class;", "Companion", "OnPaymentReadyListener", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PaymentFragment extends BaseFragment implements PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener, PaymentCompactFragment.OnPaymentCheckoutNavigationListener, AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener, AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener, StoredValueFragment.OnPaymentAddEditStoredValueNavigationListener, AddEditAddressCompactFragment.OnPaymentAddNewAddressNavigationListener, PaymentOptionsFragment.PaymentOptionsNavigationListener, PaymentDetailsFragment.OnPaymentDetailsNavigationListener, AddressListCompactFragment.AddressListCompactNavigationListener, AddEditGiftCardCompactFragment.GiftCardEventListener, WalletFragment.WalletListener, AddEditRewardsCardCompactFragment.RewardsCardEventListener, SaveDvicFragment.SaveDvicListener, PaymentOneClickFragment.OnPaymentOneClickListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Class<DpayAnalyticsService> analyticsService;
    private String authToken;
    private String clientId;
    private AddEditCreditCompactFragment creditCompactFrag;
    private AddEditCreditCardFragment creditFrag;
    private boolean displayAsNested;
    private boolean displayFormOnly;
    private String hmac;
    private OnPaymentReadyListener onPaymentReadyListener;
    private PaymentOneClickFragment oneClickFrag;
    private PaymentCompactFragment payCompactFrag;
    private PaymentCheckoutFragment payFrag;
    private boolean retainData;
    private View rootView;
    private String sessionToken;
    private boolean useLoader;
    private PaymentViewModel viewModel;

    @Inject
    public PaymentViewModelFactory viewModelFactory;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private String hmacVersion = "0";
    private PaymentDisplayType displayStyle = PaymentDisplayType.HYPERION;

    /* JADX INFO: compiled from: PaymentFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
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
    /* JADX INFO: compiled from: PaymentFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.paymentsui.fragments.PaymentFragment", f = "PaymentFragment.kt", i = {}, l = {195}, m = "initDeviceId", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return PaymentFragment.this.initDeviceId(this);
        }
    }

    private final void initRecapListeners() {
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.StoredValueFragment.OnPaymentAddEditStoredValueNavigationListener
    public void onScannerTimeout(boolean showWarning) {
    }

    @Override // com.disney.wdpro.paymentsui.fragments.StoredValueFragment.OnPaymentAddEditStoredValueNavigationListener
    public void onShowWarningDialog(boolean shouldDisplay) {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final PaymentViewModelFactory getViewModelFactory() throws UninitializedPropertyAccessException {
        PaymentViewModelFactory paymentViewModelFactory = this.viewModelFactory;
        if (paymentViewModelFactory != null) {
            return paymentViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.di.PaymentsComponentProvider");
        ((PaymentsComponentProvider) application).getPaymentsComponent().inject(this);
        this.viewModel = (PaymentViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(PaymentViewModel.class);
        loadSession();
    }

    public void onDestroy() {
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        if (this.retainData) {
            return;
        }
        getViewModelFactory().clearViewModel();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super/*androidx.fragment.app.Fragment*/.onCreateView(inflater, container, savedInstanceState);
        return setupView(inflater, container);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Multi-variable type inference failed */
    private final View setupView(LayoutInflater inflater, ViewGroup container) throws UninitializedPropertyAccessException {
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
        MutableLiveData<Double> sessionTTL = paymentViewModel2.getSessionTTL();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        final Function1<Double, Unit> function1 = new Function1<Double, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentFragment.setupView.1
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Double d) throws UninitializedPropertyAccessException {
                invoke2(d);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Double it) throws UninitializedPropertyAccessException {
                OnPaymentReadyListener onPaymentReadyListener = PaymentFragment.this.onPaymentReadyListener;
                if (onPaymentReadyListener == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
                    onPaymentReadyListener = null;
                }
                Intrinsics.checkNotNullExpressionValue(it, "it");
                onPaymentReadyListener.onTimerStarted(it.doubleValue());
                PaymentFragment.this.startSessionTimer(it.doubleValue());
            }
        };
        sessionTTL.observe(fragmentActivityRequireActivity, new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentFragment$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                PaymentFragment.setupView$lambda$0(function1, obj);
            }
        });
        this.rootView = inflater.inflate(R.layout.fragment_payment_checkout, container, false);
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
                replaceFragment$default(this, (Fragment) paymentCompactFragmentNewInstance, false, 2, (Object) null);
                this.payCompactFrag = paymentCompactFragmentNewInstance;
            } else if (i == 3) {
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
                replaceFragment$default(this, (Fragment) paymentOneClickFragmentNewInstance, false, 2, (Object) null);
                this.oneClickFrag = paymentOneClickFragmentNewInstance;
            }
        } else if (this.displayFormOnly) {
            AddEditCreditCardFragment addEditCreditCardFragment = new AddEditCreditCardFragment(objArr2 == true ? 1 : 0, z, c == true ? 1 : 0, objArr == true ? 1 : 0);
            addEditCreditCardFragment.loadData(null, requireActivity());
            replaceFragment$default(this, (Fragment) addEditCreditCardFragment, false, 2, (Object) null);
            this.creditFrag = addEditCreditCardFragment;
            PaymentViewModel paymentViewModel4 = this.viewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            } else {
                paymentViewModel = paymentViewModel4;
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
            replaceFragment$default(this, (Fragment) paymentCheckoutFragmentNewInstance, false, 2, (Object) null);
            this.payFrag = paymentCheckoutFragmentNewInstance;
        }
        PaymentViewModel paymentViewModel5 = this.viewModel;
        if (paymentViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paymentViewModel3 = paymentViewModel5;
        }
        MutableLiveData<Session> session = paymentViewModel3.getSession();
        if (session != null) {
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            final Function1<Session, Unit> function2 = new Function1<Session, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentFragment.setupView.6
                {
                    super(1);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Session session2) throws UninitializedPropertyAccessException {
                    invoke2(session2);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Session session2) throws UninitializedPropertyAccessException {
                    CardValidator cardValidator = CardValidator.INSTANCE;
                    cardValidator.setStartTime(System.currentTimeMillis());
                    PaymentViewModel paymentViewModel6 = PaymentFragment.this.viewModel;
                    if (paymentViewModel6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel6 = null;
                    }
                    if (paymentViewModel6.getSessionLoaded() && cardValidator.getFinancialSettingsHelper().isDeviceIDEnabled()) {
                        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(PaymentFragment.this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(PaymentFragment.this, null), 3, (Object) null);
                    }
                }

                /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.fragments.PaymentFragment$setupView$6$1, reason: invalid class name */
                /* JADX INFO: compiled from: PaymentFragment.kt */
                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
                @DebugMetadata(c = "com.disney.wdpro.paymentsui.fragments.PaymentFragment$setupView$6$1", f = "PaymentFragment.kt", i = {}, l = {187}, m = "invokeSuspend", n = {}, s = {})
                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    int label;
                    final /* synthetic */ PaymentFragment this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass1(PaymentFragment paymentFragment, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.this$0 = paymentFragment;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            PaymentFragment paymentFragment = this.this$0;
                            this.label = 1;
                            if (paymentFragment.initDeviceId(this) == coroutine_suspended) {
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
                }
            };
            session.observe(viewLifecycleOwner, new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentFragment$$ExternalSyntheticLambda1
                public final void onChanged(Object obj) {
                    PaymentFragment.setupView$lambda$5(function2, obj);
                }
            });
        }
        return this.rootView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupView$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupView$lambda$5(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object initDeviceId(Continuation<? super Unit> continuation) throws UninitializedPropertyAccessException {
        AnonymousClass1 anonymousClass1;
        CardValidator cardValidator;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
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
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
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

    static /* synthetic */ void replaceFragment$default(PaymentFragment paymentFragment, Fragment fragment, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        paymentFragment.replaceFragment(fragment, z);
    }

    private final <T extends Fragment> void replaceFragment(T fragment, boolean addToBackStack) {
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.payment_checkout_fragment, fragment);
        if (addToBackStack) {
            fragmentTransactionBeginTransaction.addToBackStack(fragment.getClass().getSimpleName());
        }
        fragmentTransactionBeginTransaction.commit();
    }

    static /* synthetic */ void replaceFragment$default(PaymentFragment paymentFragment, AddEditCreditCompactFragment addEditCreditCompactFragment, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        paymentFragment.replaceFragment(addEditCreditCompactFragment, z);
    }

    private final <T extends AddEditCreditCompactFragment> void replaceFragment(T fragment, boolean addToBackStack) {
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.payment_checkout_fragment, fragment);
        if (addToBackStack) {
            fragmentTransactionBeginTransaction.addToBackStack(fragment.getClass().getSimpleName());
        }
        fragmentTransactionBeginTransaction.commit();
    }

    static /* synthetic */ void replaceFragmentAndCleanBackStack$default(PaymentFragment paymentFragment, Fragment fragment, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        paymentFragment.replaceFragmentAndCleanBackStack(fragment, z);
    }

    private final <T extends Fragment> void replaceFragmentAndCleanBackStack(T fragment, boolean addToBackStack) {
        int backStackEntryCount = getChildFragmentManager().getBackStackEntryCount();
        for (int i = 0; i < backStackEntryCount; i++) {
            getChildFragmentManager().popBackStack();
        }
        replaceFragment(fragment, addToBackStack);
    }

    private final void popBackStack() {
        getChildFragmentManager().popBackStack();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof OnPaymentReadyListener) {
            this.onPaymentReadyListener = (OnPaymentReadyListener) context;
            initRecapListeners();
        } else {
            throw new RuntimeException(context + " must implement onPaymentReadyListener");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void startSessionTimer(double sessionLength) throws UninitializedPropertyAccessException {
        double d = sessionLength * ((double) 60000);
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        new Timer().schedule(new TimerTask() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentFragment$startSessionTimer$$inlined$schedule$1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() throws UninitializedPropertyAccessException {
                this.this$0.sessionNeedsExtending();
            }
        }, (long) (d - paymentViewModel.getAlertTimeInMs()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void sessionNeedsExtending() throws UninitializedPropertyAccessException {
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.sessionNeedsExtending();
    }

    private final void loadSession() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String it = arguments.getString("token");
            if (it != null) {
                Intrinsics.checkNotNullExpressionValue(it, "it");
                this.sessionToken = it;
            }
            String it2 = arguments.getString("clientId");
            if (it2 != null) {
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                this.clientId = it2;
            }
            String it3 = arguments.getString("authToken");
            if (it3 != null) {
                Intrinsics.checkNotNullExpressionValue(it3, "it");
                this.authToken = it3;
            }
            String it4 = arguments.getString("hmacToken");
            if (it4 != null) {
                Intrinsics.checkNotNullExpressionValue(it4, "it");
                this.hmac = it4;
            }
            this.useLoader = arguments.getBoolean("useLoader");
            this.displayAsNested = arguments.getBoolean("displayAsNested");
            Serializable serializable = arguments.getSerializable("displayStlye");
            if (serializable != null) {
                Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.constants.PaymentDisplayType");
                this.displayStyle = (PaymentDisplayType) serializable;
            }
            this.displayFormOnly = arguments.getBoolean("displayFormOnly");
            String it5 = arguments.getString("hmacVersion");
            if (it5 != null) {
                Intrinsics.checkNotNullExpressionValue(it5, "it");
                this.hmacVersion = it5;
            }
            this.retainData = arguments.getBoolean("shouldRetainData");
            Serializable serializable2 = arguments.getSerializable("clientInterface");
            if (serializable2 != null) {
                Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type java.lang.Class<com.disney.wdpro.paymentsui.service.DpayAnalyticsService>");
                this.analyticsService = (Class) serializable2;
            }
            arguments.getString("RECAPTCHA_SITE_KEY");
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener, com.disney.wdpro.paymentsui.fragments.AddressListCompactFragment.AddressListCompactNavigationListener, com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment.GiftCardEventListener, com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment.RewardsCardEventListener, com.disney.wdpro.paymentsui.fragments.SaveDvicFragment.SaveDvicListener
    public void navigateBack() {
        popBackStack();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener
    public void onLaunchStoredValueFragment(Map<String, String> images) {
        Intrinsics.checkNotNullParameter(images, "images");
        String str = images.get("GIFT_CARD");
        if (str == null) {
            str = "";
        }
        String str2 = images.get("REWARDS_CARD");
        replaceFragment$default(this, (Fragment) new StoredValueFragment(str, str2 != null ? str2 : "", true, this.analyticsService), false, 2, (Object) null);
        Toast.makeText(getContext(), "openAddStoredValueCard", 0).show();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener
    public void onLaunchCreditFragmentFromCheckOut(Session session, DisplayCard displayCard) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(session, "session");
        AddEditCreditCardFragment addEditCreditCardFragment = new AddEditCreditCardFragment(session, false, 2, null);
        addEditCreditCardFragment.loadData(displayCard, getActivity());
        replaceFragment$default(this, (Fragment) addEditCreditCardFragment, false, 2, (Object) null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment.OnPaymentDetailsNavigationListener
    public void onLaunchCreditFragmentFromCompact(Session session, DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(session, "session");
        launchAddEditCreditCompactFragment(displayCard);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment.OnPaymentDetailsNavigationListener
    public void onReviewOrder() throws UninitializedPropertyAccessException {
        PaymentCompactFragment paymentCompactFragment = this.payCompactFrag;
        if (paymentCompactFragment != null) {
            replaceFragment$default(this, (Fragment) paymentCompactFragment, false, 2, (Object) null);
        }
        PaymentCompactFragment paymentCompactFragment2 = this.payCompactFrag;
        if (paymentCompactFragment2 != null) {
            paymentCompactFragment2.updateView(PaymentNavigationState.Review);
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentOptionsFragment.PaymentOptionsNavigationListener
    public void onLaunchCreditFragmentFromPaymentOptions(Session session, DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(session, "session");
        launchAddEditCreditCompactFragment(displayCard);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentOptionsFragment.PaymentOptionsNavigationListener
    public void onLaunchRewardsFragmentFromPaymentOptions(Boolean isSecRequired, DisplayCard displayCard) {
        String str = CardValidator.INSTANCE.getCardImages("m").get("REWARDS_CARD");
        if (str == null) {
            str = "";
        }
        replaceFragment$default(this, (Fragment) new AddEditRewardsCardCompactFragment(isSecRequired, str, null, null, 12, null), false, 2, (Object) null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentOptionsFragment.PaymentOptionsNavigationListener
    public void onLaunchGiftFragmentFromPaymentOptions(Boolean isSecRequired, DisplayCard displayCard) {
        String str = CardValidator.INSTANCE.getCardImages("m").get("GIFT_CARD");
        if (str == null) {
            str = "";
        }
        replaceFragment$default(this, (Fragment) new AddEditGiftCardCompactFragment(isSecRequired, str, null, 4, null), false, 2, (Object) null);
    }

    private final void launchAddEditCreditCompactFragment(DisplayCard displayCard) {
        AddEditCreditCompactFragment addEditCreditCompactFragmentNewInstance$default = AddEditCreditCompactFragment.Companion.newInstance$default(AddEditCreditCompactFragment.INSTANCE, displayCard, null, null, 6, null);
        this.creditCompactFrag = addEditCreditCompactFragmentNewInstance$default;
        if (addEditCreditCompactFragmentNewInstance$default != null) {
            replaceFragment$default(this, addEditCreditCompactFragmentNewInstance$default, false, 2, (Object) null);
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment.OnPaymentDetailsNavigationListener
    public void navigateToEditGiftCardFromPaymentDetails(Boolean isSecRequired, DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        String str = CardValidator.INSTANCE.getCardImages("m").get("GIFT_CARD");
        if (str == null) {
            str = "";
        }
        replaceFragment$default(this, (Fragment) new AddEditGiftCardCompactFragment(isSecRequired, str, displayCard), false, 2, (Object) null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment.OnPaymentDetailsNavigationListener
    public void navigateToEditRewardsCardFromPaymentDetails(Boolean isSecRequired, DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        String str = CardValidator.INSTANCE.getCardImages("m").get("REWARDS_CARD");
        if (str == null) {
            str = "";
        }
        replaceFragment$default(this, (Fragment) new AddEditRewardsCardCompactFragment(isSecRequired, str, displayCard, AddEditRewardsCardCompactFragment.Flow.EDIT_FROM_PAYMENT_DETAILS), false, 2, (Object) null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener
    public void navigateToSaveDvicFragment(boolean isEditMode, boolean isFromLanding) {
        replaceFragmentAndCleanBackStack$default(this, SaveDvicFragment.INSTANCE.newInstance(isEditMode, isFromLanding), false, 2, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener
    public void onSaveCreditCard(DisplayCard displayCard) throws UninitializedPropertyAccessException {
        PaymentCheckoutFragment paymentCheckoutFragment;
        getChildFragmentManager().popBackStack();
        if (displayCard == null || (paymentCheckoutFragment = this.payFrag) == null) {
            return;
        }
        paymentCheckoutFragment.updateView(displayCard);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener
    public void onOverrideCreditCompact(DisplayCard displayCard) throws UninitializedPropertyAccessException {
        PaymentCompactFragment paymentCompactFragment = this.payCompactFrag;
        if (paymentCompactFragment != null) {
            replaceFragmentAndCleanBackStack$default(this, paymentCompactFragment, false, 2, null);
            if (displayCard != null) {
                paymentCompactFragment.replaceCreditCard(displayCard);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener, com.disney.wdpro.paymentsui.fragments.SaveDvicFragment.SaveDvicListener
    public void onSaveCreditCompact(DisplayCard displayCard) throws UninitializedPropertyAccessException {
        PaymentCompactFragment paymentCompactFragment = this.payCompactFrag;
        if (paymentCompactFragment != null) {
            replaceFragmentAndCleanBackStack$default(this, paymentCompactFragment, false, 2, null);
            if (displayCard != null) {
                paymentCompactFragment.updateView(displayCard);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment.GiftCardEventListener
    public void addStoredValueEvent(DisplayCard card) throws UninitializedPropertyAccessException {
        PaymentCompactFragment paymentCompactFragment = this.payCompactFrag;
        if (paymentCompactFragment != null) {
            replaceFragmentAndCleanBackStack$default(this, paymentCompactFragment, false, 2, null);
            if (card != null) {
                paymentCompactFragment.updateView(card);
            }
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void navigateToAddBackupPayment(DisplayCard pendingNewRewardsCard, String title) {
        Intrinsics.checkNotNullParameter(pendingNewRewardsCard, "pendingNewRewardsCard");
        Intrinsics.checkNotNullParameter(title, "title");
        AddEditCreditCompactFragment addEditCreditCompactFragmentNewInstance$default = AddEditCreditCompactFragment.Companion.newInstance$default(AddEditCreditCompactFragment.INSTANCE, null, pendingNewRewardsCard, title, 1, null);
        this.creditCompactFrag = addEditCreditCompactFragmentNewInstance$default;
        if (addEditCreditCompactFragmentNewInstance$default != null) {
            replaceFragment$default(this, addEditCreditCompactFragmentNewInstance$default, false, 2, (Object) null);
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment.RewardsCardEventListener
    public void navigateToWalletFromAddRewardsCard(DisplayCard pendingNewRewardsCard, String title, String walletHeader) {
        Intrinsics.checkNotNullParameter(pendingNewRewardsCard, "pendingNewRewardsCard");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(walletHeader, "walletHeader");
        replaceFragment$default(this, (Fragment) WalletFragment.INSTANCE.newInstance(pendingNewRewardsCard, title, walletHeader), false, 2, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment.RewardsCardEventListener
    public void navigateToPaymentCompactFromAddRewardsCardAndCleanStack() throws UninitializedPropertyAccessException {
        PaymentCompactFragment paymentCompactFragment = this.payCompactFrag;
        if (paymentCompactFragment != null) {
            paymentCompactFragment.updateView(PaymentNavigationState.UnReview);
            replaceFragmentAndCleanBackStack$default(this, paymentCompactFragment, false, 2, null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.StoredValueFragment.OnPaymentAddEditStoredValueNavigationListener
    public void onAddStoredValueCard(DisplayCard displayCard) throws UninitializedPropertyAccessException {
        PaymentCheckoutFragment paymentCheckoutFragment;
        popBackStack();
        if (displayCard == null || (paymentCheckoutFragment = this.payFrag) == null) {
            return;
        }
        paymentCheckoutFragment.updateView(displayCard);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener
    public void addNewAddressOrEdit(Address address) {
        loadAddEditAddressCompactFragment(address);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener
    public void navigateToAddressList() {
        replaceFragment$default(this, (Fragment) AddressListCompactFragment.INSTANCE.newInstance(), false, 2, (Object) null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddressListCompactFragment.AddressListCompactNavigationListener
    public void navigateToAddEditAddress(Address address) {
        loadAddEditAddressCompactFragment(address);
    }

    private final void loadAddEditAddressCompactFragment(Address address) {
        replaceFragment$default(this, (Fragment) AddEditAddressCompactFragment.INSTANCE.newInstance(address), false, 2, (Object) null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentOptionsFragment.PaymentOptionsNavigationListener, com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void onLaunchPaymentDetails() {
        replaceFragmentAndCleanBackStack$default(this, new PaymentDetailsFragment(), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment.OnPaymentAddNewAddressNavigationListener
    public void onSaveAddress() {
        popBackStack();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment.OnPaymentDetailsNavigationListener, com.disney.wdpro.paymentsui.fragments.SaveDvicFragment.SaveDvicListener
    public void navigateToWalletFragmentAndCleanStack() {
        replaceFragmentAndCleanBackStack$default(this, WalletFragment.Companion.newInstance$default(WalletFragment.INSTANCE, null, null, null, 7, null), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment.OnPaymentDetailsNavigationListener
    public void navigateToWalletFragment() {
        replaceFragment$default(this, (Fragment) WalletFragment.Companion.newInstance$default(WalletFragment.INSTANCE, null, null, null, 7, null), false, 2, (Object) null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void onLaunchEditDvicFragmentFromWallet() {
        replaceFragment(SaveDvicFragment.INSTANCE.newInstance(true, false, false), true);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment.OnPaymentDetailsNavigationListener
    public void onLaunchEditDvicFragmentFromDetails() {
        replaceFragment(SaveDvicFragment.INSTANCE.newInstance(true, false, true), true);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment.OnPaymentDetailsNavigationListener
    public void navigateToPaymentOptionsFromPaymentDetails() {
        replaceFragment$default(this, (Fragment) PaymentOptionsFragment.INSTANCE.newInstance(false), false, 2, (Object) null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment.OnPaymentDetailsNavigationListener
    public void navigateToPaymentOptionsFromEmptyPaymentDetails() {
        replaceFragmentAndCleanBackStack$default(this, PaymentOptionsFragment.INSTANCE.newInstance(false), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener
    public void navigateToPaymentOptionsFragment() {
        replaceFragmentAndCleanBackStack$default(this, PaymentOptionsFragment.INSTANCE.newInstance(false), false, 2, null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void navigateToEditCardFromWallet(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        launchAddEditCreditCompactFragment(displayCard);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void navigateToPaymentOptionsFromWallet() {
        replaceFragment$default(this, (Fragment) PaymentOptionsFragment.INSTANCE.newInstance(true), false, 2, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void navigateToPaymentCompactFromWalletAndCleanStack() throws UninitializedPropertyAccessException {
        PaymentCompactFragment paymentCompactFragment = this.payCompactFrag;
        if (paymentCompactFragment != null) {
            paymentCompactFragment.updateView(PaymentNavigationState.UnReview);
            replaceFragmentAndCleanBackStack$default(this, paymentCompactFragment, false, 2, null);
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void navigateToAddRewardsCardFromWallet(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        Boolean bool = Boolean.FALSE;
        String rewardsCardIconUrl = CardHelperKt.getRewardsCardIconUrl();
        if (rewardsCardIconUrl == null) {
            rewardsCardIconUrl = "";
        }
        replaceFragment$default(this, (Fragment) new AddEditRewardsCardCompactFragment(bool, rewardsCardIconUrl, displayCard, AddEditRewardsCardCompactFragment.Flow.ADD_SAVED_CARD_TO_ORDER), false, 2, (Object) null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void navigateToEditRewardsCardFromWallet(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        Boolean bool = Boolean.FALSE;
        String rewardsCardIconUrl = CardHelperKt.getRewardsCardIconUrl();
        if (rewardsCardIconUrl == null) {
            rewardsCardIconUrl = "";
        }
        replaceFragment$default(this, (Fragment) new AddEditRewardsCardCompactFragment(bool, rewardsCardIconUrl, displayCard, AddEditRewardsCardCompactFragment.Flow.EDIT_FROM_WALLET), false, 2, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener
    public void onReadyToProcess(boolean ready, List<BasicCardDetails> cards) throws UninitializedPropertyAccessException {
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.onReadyToProcess(ready, cards);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentOneClickFragment.OnPaymentOneClickListener
    public void onCanModifyAmount(boolean ready) throws UninitializedPropertyAccessException {
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.onCanModifyAmount(ready);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment.GiftCardEventListener
    public void onAppliedAmountChange(DisplayCard card) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(card, "card");
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.onAppliedAmountChange(card);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener
    public void onSessionLoaded(boolean loaded, Throwable error) throws UninitializedPropertyAccessException {
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.onSessionLoaded(loaded, error);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener
    public void onCardsProcessed(boolean processed, ProcessedCards cards, Throwable error, boolean canRetry) throws UninitializedPropertyAccessException {
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.onCardsProcessed(processed, cards, error, canRetry);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener
    public void onCardsRemoved(DisplayCard removed) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(removed, "removed");
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        String cardToken = removed.getDetails().getCardToken();
        Intrinsics.checkNotNullExpressionValue(cardToken, "removed.details.cardToken");
        paymentViewModel.removeWalletCard$dpay_ui_release(cardToken);
        navigateBack();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener
    public void canUseNavLink(boolean isAvailable, CardTypeEnum cardTypeToPreSelect) throws UninitializedPropertyAccessException {
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.canUseNavLink(isAvailable, cardTypeToPreSelect);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment.OnPaymentDetailsNavigationListener
    public void onUserEvent(PaymentsAnalyticsEvent event) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(event, "event");
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.onUserEvent(event);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener
    public void trackAction(PaymentsAnalyticsEvent event, Map<String, String> contextMap) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.trackAction(event, contextMap);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener, com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment.OnPaymentAddNewAddressNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentOptionsFragment.PaymentOptionsNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment.OnPaymentDetailsNavigationListener, com.disney.wdpro.paymentsui.fragments.AddressListCompactFragment.AddressListCompactNavigationListener, com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment.GiftCardEventListener, com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void updatePaymentHeader(String title) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(title, "title");
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.updatePaymentHeader(title);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener, com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment.GiftCardEventListener, com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment.RewardsCardEventListener
    public void onLoading(boolean loading) throws UninitializedPropertyAccessException {
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.onLoading(loading);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.utils.DpayListener
    public void onError(String title, String subtitle, Throwable error) throws UninitializedPropertyAccessException {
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.OnPaymentCheckoutNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentOptionsFragment.PaymentOptionsNavigationListener, com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment.OnPaymentDetailsNavigationListener, com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void isViewCompact(boolean compact) throws UninitializedPropertyAccessException {
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.isViewCompact(compact);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener
    public void onCameraRequest() throws UninitializedPropertyAccessException {
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.onCameraRequest();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.PaymentOneClickFragment.OnPaymentOneClickListener
    public void onOneClickPaymentEvent(DisplayCard card) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(card, "card");
        OnPaymentReadyListener onPaymentReadyListener = this.onPaymentReadyListener;
        if (onPaymentReadyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentReadyListener");
            onPaymentReadyListener = null;
        }
        onPaymentReadyListener.onOneClickPaymentEvent(card);
    }

    /* JADX INFO: compiled from: PaymentFragment.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J5\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00172\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010\"\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020 H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u0002H\u0016¢\u0006\u0004\b.\u0010\fJ\u0017\u00100\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u0002H\u0016¢\u0006\u0004\b0\u0010\fJ\u000f\u00101\u001a\u00020\u0007H\u0016¢\u0006\u0004\b1\u0010(J\u0017\u00102\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b2\u0010\u0010J!\u00106\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u00022\b\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b6\u00107¨\u00068"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$OnPaymentReadyListener;", "Lcom/disney/wdpro/paymentsui/utils/DpayListener;", "", "ready", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "cards", "", "onReadyToProcess", "(ZLjava/util/List;)V", "canModify", "onCanModifyAmount", "(Z)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "onAppliedAmountChange", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "loaded", "", "error", "onSessionLoaded", "(ZLjava/lang/Throwable;)V", "processed", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "canRetry", "onCardsProcessed", "(ZLcom/disney/wdpro/payments/models/ProcessedCards;Ljava/lang/Throwable;Z)V", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "event", "onUserEvent", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;)V", "", "", "contextMap", "trackAction", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Ljava/util/Map;)V", "title", "updatePaymentHeader", "(Ljava/lang/String;)V", "sessionNeedsExtending", "()V", "", "minutes", "onTimerStarted", "(D)V", "loading", "onLoading", "compact", "isViewCompact", "onCameraRequest", "onOneClickPaymentEvent", "available", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "cardTypeToPreSelect", "canUseNavLink", "(ZLcom/disney/wdpro/payments/models/enums/CardTypeEnum;)V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface OnPaymentReadyListener extends DpayListener {
        void canUseNavLink(boolean available, CardTypeEnum cardTypeToPreSelect);

        void isViewCompact(boolean compact);

        void onAppliedAmountChange(DisplayCard card);

        void onCameraRequest();

        void onCanModifyAmount(boolean canModify);

        void onCardsProcessed(boolean processed, ProcessedCards cards, Throwable error, boolean canRetry);

        void onLoading(boolean loading);

        void onOneClickPaymentEvent(DisplayCard card);

        void onReadyToProcess(boolean ready, List<BasicCardDetails> cards);

        void onSessionLoaded(boolean loaded, Throwable error);

        void onTimerStarted(double minutes);

        void onUserEvent(PaymentsAnalyticsEvent event);

        void sessionNeedsExtending();

        void trackAction(PaymentsAnalyticsEvent event, Map<String, String> contextMap);

        void updatePaymentHeader(String title);

        /* JADX INFO: compiled from: PaymentFragment.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class DefaultImpls {
            public static void canUseNavLink(OnPaymentReadyListener onPaymentReadyListener, boolean z, CardTypeEnum cardTypeEnum) {
            }

            public static void displayErrorMessage(OnPaymentReadyListener onPaymentReadyListener, String message) {
                Intrinsics.checkNotNullParameter(message, "message");
            }

            public static void isViewCompact(OnPaymentReadyListener onPaymentReadyListener, boolean z) {
            }

            public static void onLoading(OnPaymentReadyListener onPaymentReadyListener, boolean z) {
            }

            public static void onOneClickPaymentEvent(OnPaymentReadyListener onPaymentReadyListener, DisplayCard card) {
                Intrinsics.checkNotNullParameter(card, "card");
            }

            public static void onTimerStarted(OnPaymentReadyListener onPaymentReadyListener, double d) {
            }

            public static void onUserEvent(OnPaymentReadyListener onPaymentReadyListener, PaymentsAnalyticsEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
            }

            public static void trackAction(OnPaymentReadyListener onPaymentReadyListener, PaymentsAnalyticsEvent event, Map<String, String> contextMap) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(contextMap, "contextMap");
            }

            public static void updatePaymentHeader(OnPaymentReadyListener onPaymentReadyListener, String title) {
                Intrinsics.checkNotNullParameter(title, "title");
            }

            public static void onError(OnPaymentReadyListener onPaymentReadyListener, String title, String subtitle, Throwable th) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(subtitle, "subtitle");
                DpayListener.DefaultImpls.onError(onPaymentReadyListener, title, subtitle, th);
            }
        }
    }

    /* JADX INFO: compiled from: PaymentFragment.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J|\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u000b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$Companion;", "", "()V", "newInstance", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "sessionToken", "", "paymentClient", "authToken", "hmac", "useLoader", "", "displayAsNested", "displayStyle", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "formOnly", "hmacVersion", "analyticsService", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "shouldRetainData", "siteId", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        @JvmOverloads
        public final PaymentFragment newInstance(String sessionToken, String paymentClient, String authToken, String hmac, boolean useLoader, boolean displayAsNested, PaymentDisplayType displayStyle, boolean formOnly, String hmacVersion, DpayAnalyticsService analyticsService, boolean shouldRetainData, String siteId) {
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
            bundle.putSerializable("displayStlye", displayStyle);
            bundle.putBoolean("displayFormOnly", formOnly);
            bundle.putString("hmacVersion", hmacVersion);
            bundle.putString("RECAPTCHA_SITE_KEY", siteId);
            bundle.putBoolean("shouldRetainData", shouldRetainData);
            if (analyticsService != null) {
                bundle.putSerializable("clientInterface", analyticsService.getClass());
            }
            paymentFragment.setArguments(bundle);
            return paymentFragment;
        }
    }
}
