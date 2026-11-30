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
import androidx.fragment.app.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.paymentsui.activities.AddCreditCardActivity;
import com.disney.wdpro.paymentsui.activities.AddStoredValueActivity;
import com.disney.wdpro.paymentsui.view.CreditCardSummaryView;
import com.disney.wdpro.paymentsui.view.StoredValueSummaryView;
import com.disney.wdpro.paymentsui.view.WalletCardSummaryView;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionCheckBox;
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
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import r30.BasicCardDetails;
import r30.DisplayCard;
import t30.c0;
import t30.d0;
import t30.f0;
import t30.g0;
import t30.v;
import t30.x;
import t30.z;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u009c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t*\b\u009e\u0001¡\u0001¤\u0001§\u0001\u0018\u0000 ´\u00012\u00020\u00012\u00020\u0002:\u0003µ\u0001nB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u0019\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u0019\u0010!\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\u0018H\u0002¢\u0006\u0004\b!\u0010\u001eJ\u001f\u0010$\u001a\u00020\u00052\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\"H\u0002¢\u0006\u0004\b$\u0010%J)\u0010'\u001a\u00020\u00052\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\"2\b\b\u0002\u0010&\u001a\u00020\u0018H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0018H\u0002¢\u0006\u0004\b)\u0010*J'\u0010-\u001a\u00020\u00052\u0006\u0010,\u001a\u00020+2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\"H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u00052\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0005H\u0002¢\u0006\u0004\b3\u0010\u0004J\u000f\u00104\u001a\u00020\u0005H\u0002¢\u0006\u0004\b4\u0010\u0004J\u000f\u00105\u001a\u00020\u0005H\u0002¢\u0006\u0004\b5\u0010\u0004J\u0017\u00107\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u0018H\u0002¢\u0006\u0004\b7\u0010\u001eJ\u0017\u00108\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u0018H\u0002¢\u0006\u0004\b8\u0010\u001eJ\u0017\u00109\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u0018H\u0002¢\u0006\u0004\b9\u0010\u001eJ\u0017\u0010<\u001a\u00020\u00052\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b<\u0010=J\u001f\u0010>\u001a\u00020\u00052\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\"H\u0002¢\u0006\u0004\b>\u0010%J\u000f\u0010?\u001a\u00020\u0018H\u0002¢\u0006\u0004\b?\u0010*J\u0017\u0010@\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0005H\u0002¢\u0006\u0004\bB\u0010\u0004J\u0017\u0010C\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\bC\u0010AJ\u000f\u0010D\u001a\u00020\u0005H\u0002¢\u0006\u0004\bD\u0010\u0004J\u000f\u0010E\u001a\u00020:H\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0005H\u0016¢\u0006\u0004\bG\u0010\u0004J\u0019\u0010J\u001a\u00020\u00052\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bJ\u0010KJ-\u0010Q\u001a\u0004\u0018\u00010P2\u0006\u0010M\u001a\u00020L2\b\u0010O\u001a\u0004\u0018\u00010N2\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bQ\u0010RJ\u0017\u0010U\u001a\u00020\u00052\u0006\u0010T\u001a\u00020SH\u0016¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u0005H\u0016¢\u0006\u0004\bW\u0010\u0004J)\u0010]\u001a\u00020\u00052\u0006\u0010Y\u001a\u00020X2\u0006\u0010Z\u001a\u00020X2\b\u0010\\\u001a\u0004\u0018\u00010[H\u0016¢\u0006\u0004\b]\u0010^J\u001f\u0010a\u001a\u00020\u00052\u0006\u0010_\u001a\u00020\u00162\b\b\u0002\u0010`\u001a\u00020\u0018¢\u0006\u0004\ba\u0010\u001bJ\r\u0010b\u001a\u00020\u0005¢\u0006\u0004\bb\u0010\u0004J\u0019\u0010d\u001a\u00020\u00052\b\b\u0002\u0010c\u001a\u00020\u0018H\u0000¢\u0006\u0004\bd\u0010\u001eJ!\u0010h\u001a\u00020\u00052\u0006\u0010f\u001a\u00020e2\b\b\u0002\u0010g\u001a\u00020\u0018H\u0000¢\u0006\u0004\bh\u0010iJ+\u0010n\u001a\u00020\u00052\u0006\u0010k\u001a\u00020j2\u0012\u0010m\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020:0lH\u0016¢\u0006\u0004\bn\u0010oJ\u000f\u0010p\u001a\u00020\u0005H\u0016¢\u0006\u0004\bp\u0010\u0004J\u000f\u0010q\u001a\u00020\u0005H\u0016¢\u0006\u0004\bq\u0010\u0004R\u0018\u0010s\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010v\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010x\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010z\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010yR\u0016\u0010{\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010yR\u001c\u0010}\u001a\b\u0012\u0004\u0012\u00020|0\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u0019\u0010\u0080\u0001\u001a\u00020\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R%\u0010\u0082\u0001\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020:0l8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001a\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0017\u00100\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b0\u0010\u0087\u0001R\u001a\u0010\u0089\u0001\u001a\u00030\u0088\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R#\u0010\u008d\u0001\u001a\f\u0012\u0005\u0012\u00030\u008c\u0001\u0018\u00010\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001a\u0010\u0090\u0001\u001a\u00030\u008f\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001a\u0010\u0093\u0001\u001a\u00030\u0092\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0018\u0010\u0095\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0095\u0001\u0010yR\u0018\u0010\u0096\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010yR\u0018\u0010\u0097\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0097\u0001\u0010yR\u0018\u0010\u0098\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010yR&\u0010\u009a\u0001\u001a\u000f\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020:0\u0099\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u0083\u0001R\u001c\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u009b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0018\u0010\u009f\u0001\u001a\u00030\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0018\u0010¢\u0001\u001a\u00030¡\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u0018\u0010¥\u0001\u001a\u00030¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u0018\u0010¨\u0001\u001a\u00030§\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u0019\u0010¬\u0001\u001a\u0004\u0018\u00010r8BX\u0082\u0004¢\u0006\b\u001a\u0006\bª\u0001\u0010«\u0001R*\u0010®\u0001\u001a\u00030\u00ad\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001\"\u0006\b²\u0001\u0010³\u0001¨\u0006¶\u0001"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/k;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/paymentsui/fragments/t$b;", "<init>", "()V", "", "c3", "j3", "d3", "p4", "F3", "", "price", "i3", "(D)V", "b4", "s4", "e3", "Lcom/disney/wdpro/payments/models/m;", "processedCards", "E3", "(Lcom/disney/wdpro/payments/models/m;)V", "Lr30/b;", "card", "", "loadDvic", "o3", "(Lr30/b;Z)V", "isChecked", "g4", "(Z)V", "a4", "reloadCards", "m4", "", "cards", "l3", "(Ljava/util/List;)V", "shouldRerunPrice", "v3", "(Ljava/util/List;Z)V", "b3", "()Z", "Lv30/c$a;", "cardCount", "k4", "(Lv30/c$a;Ljava/util/List;)V", "Lcom/disney/wdpro/payments/models/n;", "session", "k3", "(Lcom/disney/wdpro/payments/models/n;)V", "a3", "h4", "j4", "shouldEnable", "l4", "o4", "f3", "", "token", "e4", "(Ljava/lang/String;)V", "D3", "i4", "c4", "(Lr30/b;)V", "U3", "W3", "V3", "getAnalyticsPageName", "()Ljava/lang/String;", "onDestroyView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onResume", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "displayCard", "initialLoad", "q4", "hideKeyboard", "open", "Y3", "Lg30/a;", "cardType", "lock", "X3", "(Lg30/a;Z)V", "Ln30/c;", "event", "", "contextMap", "a", "(Ln30/c;Ljava/util/Map;)V", "t", "F", "Lnp/l;", "_binding", "Lnp/l;", "Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView;", "stagedCardView", "Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView;", "shouldLoadDvic", "Z", "dvicRadioSelected", "prevReadyState", "Lr30/a;", "previousCards", "Ljava/util/List;", "Ln30/a;", "displayStyle", "Ln30/a;", "images", "Ljava/util/Map;", "Lv30/c;", "viewModel", "Lv30/c;", "Lcom/disney/wdpro/payments/models/n;", "Lcom/disney/wdpro/paymentsui/fragments/k$b;", "onPaymentCheckoutNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/k$b;", "Ljava/lang/Class;", "Ls30/a;", "analyticsService", "Ljava/lang/Class;", "Lv80/s;", "keyboardUtil", "Lv80/s;", "Lt30/p;", "deleteWarning", "Lt30/p;", "canModifyPrice", "wasPriceUpdated", "wasCreditDeclined", "isNestedFlow", "", "analyticsContextMap", "Lcom/disney/wdpro/paymentsui/fragments/t;", "walletConsentFragment", "Lcom/disney/wdpro/paymentsui/fragments/t;", "com/disney/wdpro/paymentsui/fragments/k$d", "blankCreditSummaryViewListener", "Lcom/disney/wdpro/paymentsui/fragments/k$d;", "com/disney/wdpro/paymentsui/fragments/k$e", "creditSummaryViewListener", "Lcom/disney/wdpro/paymentsui/fragments/k$e;", "com/disney/wdpro/paymentsui/fragments/k$k", "walletSummaryViewListener", "Lcom/disney/wdpro/paymentsui/fragments/k$k;", "com/disney/wdpro/paymentsui/fragments/k$j", "storedValueSummaryViewListener", "Lcom/disney/wdpro/paymentsui/fragments/k$j;", "g3", "()Lnp/l;", "binding", "Lv30/d;", "viewModelFactory", "Lv30/d;", "h3", "()Lv30/d;", "setViewModelFactory", "(Lv30/d;)V", "Companion", "b", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nPaymentCheckoutFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentCheckoutFragment.kt\ncom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1544:1\n1#2:1545\n1869#3,2:1546\n774#3:1548\n865#3,2:1549\n774#3:1551\n865#3,2:1552\n1761#3,3:1554\n1761#3,3:1557\n1056#3:1560\n774#3:1561\n865#3,2:1562\n1869#3,2:1564\n774#3:1566\n865#3,2:1567\n*S KotlinDebug\n*F\n+ 1 PaymentCheckoutFragment.kt\ncom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment\n*L\n954#1:1546,2\n1037#1:1548\n1037#1:1549,2\n1038#1:1551\n1038#1:1552,2\n1118#1:1554,3\n1119#1:1557,3\n1235#1:1560\n1235#1:1561\n1235#1:1562,2\n1244#1:1564,2\n391#1:1566\n391#1:1567,2\n*E\n"})
public final class k extends com.disney.wdpro.commons.f implements t.b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private np.l _binding;
    private Class<s30.a> analyticsService;
    private boolean canModifyPrice;
    private t30.p deleteWarning;
    private boolean dvicRadioSelected;
    private Map<String, String> images;
    private boolean isNestedFlow;
    private v80.s keyboardUtil;
    private b onPaymentCheckoutNavigationListener;
    private com.disney.wdpro.payments.models.n session;
    private CreditCardSummaryView stagedCardView;
    private v30.c viewModel;
    private t walletConsentFragment;
    private boolean wasCreditDeclined;
    private boolean wasPriceUpdated;
    private boolean shouldLoadDvic = true;
    private boolean prevReadyState = true;
    private List<BasicCardDetails> previousCards = CollectionsKt.emptyList();
    private n30.a displayStyle = n30.a.HYPERION;
    private Map<String, String> analyticsContextMap = new LinkedHashMap();
    private final d blankCreditSummaryViewListener = new d();
    private final e creditSummaryViewListener = new e();
    private final C0030k walletSummaryViewListener = new C0030k();
    private final j storedValueSummaryViewListener = new j();

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.fragments.k$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jc\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00042\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/k$a;", "", "<init>", "()V", "", "sessionToken", "paymentClient", "authToken", "hmac", "", "useLoader", "displayAsNested", "Ln30/a;", "displayStyle", "hmacVersion", "Ljava/lang/Class;", "Ls30/a;", "analyticsService", "Lcom/disney/wdpro/paymentsui/fragments/k;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLn30/a;Ljava/lang/String;Ljava/lang/Class;)Lcom/disney/wdpro/paymentsui/fragments/k;", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @JvmOverloads
        public final k a(String sessionToken, String paymentClient, String authToken, String hmac, boolean useLoader, boolean displayAsNested, n30.a displayStyle, String hmacVersion, Class<s30.a> analyticsService) {
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            Intrinsics.checkNotNullParameter(paymentClient, "paymentClient");
            Intrinsics.checkNotNullParameter(authToken, "authToken");
            Intrinsics.checkNotNullParameter(hmac, "hmac");
            Intrinsics.checkNotNullParameter(displayStyle, "displayStyle");
            Intrinsics.checkNotNullParameter(hmacVersion, "hmacVersion");
            k kVar = new k();
            Bundle bundle = new Bundle();
            bundle.putString("token", sessionToken);
            bundle.putString("clientId", paymentClient);
            bundle.putString("authToken", authToken);
            bundle.putString("hmacToken", hmac);
            bundle.putBoolean("useLoader", useLoader);
            bundle.putBoolean("displayAsNested", displayAsNested);
            bundle.putSerializable("displayStlye", displayStyle);
            bundle.putString("hmacVersion", hmacVersion);
            bundle.putSerializable("clientInterface", analyticsService);
            kVar.setArguments(bundle);
            return kVar;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\nH&¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0004H&¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010 \u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00112\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH&¢\u0006\u0004\b \u0010!J3\u0010%\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010#2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010$\u001a\u00020\u0011H&¢\u0006\u0004\b%\u0010&J!\u0010*\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00112\b\u0010)\u001a\u0004\u0018\u00010(H&¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J+\u00101\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0006H&¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0006H&¢\u0006\u0004\b5\u00104¨\u00066À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/k$b;", "Lt30/v;", "Lcom/disney/wdpro/payments/models/n;", "session", "Lr30/b;", "displayCard", "", "M", "(Lcom/disney/wdpro/payments/models/n;Lr30/b;)V", "", "", "images", "t0", "(Ljava/util/Map;)V", "header", "b", "(Ljava/lang/String;)V", "", "ready", "", "Lr30/a;", "cards", "e", "(ZLjava/util/List;)V", "g", "(Z)V", "card", "h", "(Lr30/b;)V", "loaded", "", "error", "f", "(ZLjava/lang/Throwable;)V", "processed", "Lcom/disney/wdpro/payments/models/m;", "canRetry", "d", "(ZLcom/disney/wdpro/payments/models/m;Ljava/lang/Throwable;Z)V", "isAvailable", "Lg30/a;", "cardTypeToPreSelect", "B", "(ZLg30/a;)V", "Ln30/c;", "event", "o", "(Ln30/c;)V", "contextMap", "a", "(Ln30/c;Ljava/util/Map;)V", "F", "()V", "t", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface b extends v {
        static /* synthetic */ void m2(b bVar, com.disney.wdpro.payments.models.n nVar, DisplayCard displayCard, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onLaunchCreditFragmentFromCheckOut");
            }
            if ((i & 2) != 0) {
                displayCard = null;
            }
            bVar.M(nVar, displayCard);
        }

        void B(boolean isAvailable, g30.a cardTypeToPreSelect);

        void F();

        void M(com.disney.wdpro.payments.models.n session, DisplayCard displayCard);

        default void a(n30.c event, Map<String, String> contextMap) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        }

        void b(String header);

        void d(boolean processed, com.disney.wdpro.payments.models.m cards, Throwable error, boolean canRetry);

        void e(boolean ready, List<BasicCardDetails> cards);

        void f(boolean loaded, Throwable error);

        void g(boolean ready);

        void h(DisplayCard card);

        default void o(n30.c event) {
            Intrinsics.checkNotNullParameter(event, "event");
        }

        void t();

        void t0(Map<String, String> images);
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[g30.b.values().length];
            try {
                iArr[g30.b.SV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g30.b.GC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"com/disney/wdpro/paymentsui/fragments/k$d", "Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView$b;", "Lr30/b;", "card", "", "a", "(Lr30/b;)V", "d", "()V", "b", "c", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class d implements CreditCardSummaryView.b {
        d() {
        }

        @Override // com.disney.wdpro.paymentsui.view.CreditCardSummaryView.b
        public void a(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
        }

        @Override // com.disney.wdpro.paymentsui.view.CreditCardSummaryView.b
        public void b(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
        }

        @Override // com.disney.wdpro.paymentsui.view.CreditCardSummaryView.b
        public void c(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
        }

        @Override // com.disney.wdpro.paymentsui.view.CreditCardSummaryView.b
        public void d() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"com/disney/wdpro/paymentsui/fragments/k$e", "Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView$b;", "Lr30/b;", "card", "", "a", "(Lr30/b;)V", "d", "()V", "b", "c", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class e implements CreditCardSummaryView.b {
        e() {
        }

        @Override // com.disney.wdpro.paymentsui.view.CreditCardSummaryView.b
        public void a(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
            v30.c cVar = k.this.viewModel;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar = null;
            }
            v30.c.B1(cVar, card, false, 2, null);
        }

        @Override // com.disney.wdpro.paymentsui.view.CreditCardSummaryView.b
        public void b(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
            k.Z3(k.this, false, 1, null);
        }

        @Override // com.disney.wdpro.paymentsui.view.CreditCardSummaryView.b
        public void c(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
            v30.c cVar = k.this.viewModel;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar = null;
            }
            v30.c.B1(cVar, card, false, 2, null);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // com.disney.wdpro.paymentsui.view.CreditCardSummaryView.b
        public void d() throws NoWhenBranchMatchedException, IOException {
            k.this.hideKeyboard();
            k.this.a3();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$hideKeyboard$1", f = "PaymentCheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return k.this.new f(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Object systemService = k.this.requireActivity().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            if (inputMethodManager.isAcceptingText()) {
                View view = k.this.getView();
                inputMethodManager.hideSoftInputFromWindow(view != null ? view.getWindowToken() : null, 0);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$loadStoredValueData$1$6", f = "PaymentCheckoutFragment.kt", i = {}, l = {982}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class g extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ StoredValueSummaryView $cardSummary;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$loadStoredValueData$1$6$1", f = "PaymentCheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ StoredValueSummaryView $cardSummary;
            int label;
            final /* synthetic */ k this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(k kVar, StoredValueSummaryView storedValueSummaryView, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = kVar;
                this.$cardSummary = storedValueSummaryView;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$cardSummary, continuation);
            }

            public final Object invokeSuspend(Object obj) throws InterruptedException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Thread.sleep(200L);
                Context context = this.this$0.getContext();
                Object systemService = context != null ? context.getSystemService("input_method") : null;
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                ((InputMethodManager) systemService).showSoftInput(this.$cardSummary.getBinding().cvvInputTxt, 2);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(StoredValueSummaryView storedValueSummaryView, Continuation<? super g> continuation) {
            super(2, continuation);
            this.$cardSummary = storedValueSummaryView;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return k.this.new g(this.$cardSummary, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                l0 l0VarB = g1.b();
                a aVar = new a(k.this, this.$cardSummary, null);
                this.label = 1;
                if (kotlinx.coroutines.i.g(l0VarB, aVar, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 PaymentCheckoutFragment.kt\ncom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment\n*L\n1#1,328:1\n1235#2:329\n*E\n"})
    public static final class h<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            g30.b issuer = ((DisplayCard) t).getIssuer();
            g30.b bVar = g30.b.GC;
            return ComparisonsKt.compareValues(Boolean.valueOf(issuer != bVar), Boolean.valueOf(((DisplayCard) t2).getIssuer() != bVar));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$openWallet$1", f = "PaymentCheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class i extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $open;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(boolean z, Continuation<? super i> continuation) {
            super(2, continuation);
            this.$open = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return k.this.new i(this.$open, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            LinearLayout linearLayout;
            LinearLayout linearLayout2;
            LinearLayout linearLayout3;
            Button button;
            LinearLayout linearLayout4;
            LinearLayout linearLayout5;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            np.l lVar = k.this.get_binding();
            int i = 8;
            if (lVar != null && (linearLayout5 = lVar.walletErrorLayout) != null) {
                linearLayout5.setVisibility(t30.e.INSTANCE.L() ? 0 : 8);
            }
            np.l lVar2 = k.this.get_binding();
            if (lVar2 != null && (linearLayout4 = lVar2.walletReloadIndicator) != null) {
                linearLayout4.setVisibility(t30.e.INSTANCE.M() ? 0 : 8);
            }
            np.l lVar3 = k.this.get_binding();
            if (lVar3 != null && (button = lVar3.addCreditCardToWalletButton) != null) {
                button.setVisibility(k.this.i4() ? 0 : 8);
            }
            np.l lVar4 = k.this.get_binding();
            if (lVar4 != null && (linearLayout3 = lVar4.displayCreditCardLayout) != null) {
                linearLayout3.setVisibility(this.$open ? 8 : 0);
            }
            np.l lVar5 = k.this.get_binding();
            if (lVar5 != null && (linearLayout2 = lVar5.displayWalletCardsLayout) != null) {
                linearLayout2.setVisibility(this.$open ? 0 : 8);
            }
            np.l lVar6 = k.this.get_binding();
            if (lVar6 != null && (linearLayout = lVar6.walletPartialFailureLayout) != null) {
                t30.e eVar = t30.e.INSTANCE;
                if (eVar.N()) {
                    eVar.p();
                    i = 0;
                }
                linearLayout.setVisibility(i);
            }
            if (this.$open) {
                b bVar = k.this.onPaymentCheckoutNavigationListener;
                if (bVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    bVar = null;
                }
                bVar.e(false, CollectionsKt.emptyList());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0006J\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u0006J\u0019\u0010\r\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"com/disney/wdpro/paymentsui/fragments/k$j", "Lcom/disney/wdpro/paymentsui/view/StoredValueSummaryView$a;", "Lr30/b;", "card", "", "b", "(Lr30/b;)V", "", "zeroAmountExcepted", "e", "(Lr30/b;Z)V", "c", "a", "d", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class j implements StoredValueSummaryView.a {
        j() {
        }

        @Override // com.disney.wdpro.paymentsui.view.StoredValueSummaryView.a
        public void a(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
            v30.c cVar = k.this.viewModel;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar = null;
            }
            v30.c.E1(cVar, card, false, 2, null);
        }

        @Override // com.disney.wdpro.paymentsui.view.StoredValueSummaryView.a
        public void b(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
            b bVar = k.this.onPaymentCheckoutNavigationListener;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                bVar = null;
            }
            bVar.h(card);
            k.this.wasPriceUpdated = true;
        }

        @Override // com.disney.wdpro.paymentsui.view.StoredValueSummaryView.a
        public void c(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
            b bVar = k.this.onPaymentCheckoutNavigationListener;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                bVar = null;
            }
            bVar.e(false, CollectionsKt.emptyList());
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // com.disney.wdpro.paymentsui.view.StoredValueSummaryView.a
        public void d(DisplayCard card) throws NoWhenBranchMatchedException, IOException {
            k.this.a3();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // com.disney.wdpro.paymentsui.view.StoredValueSummaryView.a
        public void e(DisplayCard card, boolean zeroAmountExcepted) throws NoWhenBranchMatchedException, IOException {
            Intrinsics.checkNotNullParameter(card, "card");
            v30.c cVar = k.this.viewModel;
            v30.c cVar2 = null;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar = null;
            }
            cVar.Q();
            v30.c cVar3 = k.this.viewModel;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                cVar2 = cVar3;
            }
            cVar2.D1(card, zeroAmountExcepted);
            k.this.a3();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.fragments.k$k, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"com/disney/wdpro/paymentsui/fragments/k$k", "Lcom/disney/wdpro/paymentsui/view/WalletCardSummaryView$a;", "Lr30/b;", "card", "", "c", "(Lr30/b;)V", "a", "b", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class C0030k implements WalletCardSummaryView.a {
        C0030k() {
        }

        @Override // com.disney.wdpro.paymentsui.view.WalletCardSummaryView.a
        public void a(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
            b bVar = k.this.onPaymentCheckoutNavigationListener;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                bVar = null;
            }
            bVar.o(n30.c.CheckoutPaymentWalletEdit);
            k.this.W3(card);
        }

        @Override // com.disney.wdpro.paymentsui.view.WalletCardSummaryView.a
        public void b(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
            k.this.c4(card);
        }

        @Override // com.disney.wdpro.paymentsui.view.WalletCardSummaryView.a
        public void c(DisplayCard card) {
            v30.c cVar;
            Intrinsics.checkNotNullParameter(card, "card");
            v30.c cVar2 = k.this.viewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar2 = null;
            }
            cVar2.j1();
            v30.c cVar3 = k.this.viewModel;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar = null;
            } else {
                cVar = cVar3;
            }
            v30.c.L(cVar, card, false, false, 6, null);
            k.this.Y3(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A3(StoredValueSummaryView storedValueSummaryView) {
        storedValueSummaryView.y();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B3(StoredValueSummaryView storedValueSummaryView) {
        storedValueSummaryView.y();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C3(DisplayCard displayCard, k kVar) {
        t30.e.INSTANCE.Y();
        displayCard.C(true);
        String strO = displayCard.getDetails().o();
        Intrinsics.checkNotNullExpressionValue(strO, "getCardToken(...)");
        kVar.e4(strO);
        return Unit.INSTANCE;
    }

    private final void D3(List<DisplayCard> cards) {
        LinearLayout linearLayout;
        TextView textView;
        LinearLayout linearLayout2;
        np.l lVar = get_binding();
        if (lVar != null && (linearLayout2 = lVar.walletCardDisplayContainer) != null) {
            linearLayout2.removeAllViews();
        }
        np.l lVar2 = get_binding();
        if (lVar2 != null && (textView = lVar2.selectWalletCardLabel) != null) {
            t30.e.INSTANCE.p();
            textView.setText(f0.f(this, "payment_select_wallet_card_label"));
        }
        List<DisplayCard> list = cards;
        if (list == null || list.isEmpty()) {
            return;
        }
        List listSortedWith = CollectionsKt.sortedWith(cards, new h());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSortedWith) {
            DisplayCard displayCard = (DisplayCard) obj;
            if (displayCard.getIssuer() != g30.b.SV && displayCard.getIssuer() != g30.b.GC) {
                arrayList.add(obj);
            } else if (!displayCard.getWasRemoved()) {
                q4(displayCard, true);
            }
        }
        for (DisplayCard displayCard2 : CollectionsKt.sortedWith(arrayList, new t30.i(false, 1, null))) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            WalletCardSummaryView walletCardSummaryView = new WalletCardSummaryView(contextRequireContext, null);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.bottomMargin = 20;
            walletCardSummaryView.setLayoutParams(layoutParams);
            walletCardSummaryView.g(displayCard2);
            walletCardSummaryView.setSummaryViewListener(this.walletSummaryViewListener);
            v30.c cVar = this.viewModel;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar = null;
            }
            walletCardSummaryView.f(cVar.getIsOrderCompleted());
            np.l lVar3 = get_binding();
            if (lVar3 != null && (linearLayout = lVar3.walletCardDisplayContainer) != null) {
                linearLayout.addView(walletCardSummaryView);
            }
        }
        if (t30.e.INSTANCE.N()) {
            v30.c cVar2 = this.viewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar2 = null;
            }
            List list2 = (List) cVar2.h0().getValue();
            if (list2 == null || !list2.isEmpty()) {
                return;
            }
            v30.c cVar3 = this.viewModel;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar3 = null;
            }
            List list3 = (List) cVar3.j0().getValue();
            if (list3 == null || !list3.isEmpty()) {
                return;
            }
            Z3(this, false, 1, null);
        }
    }

    private final void E3(com.disney.wdpro.payments.models.m processedCards) {
        DisplayCard card;
        Map<String, com.disney.wdpro.payments.models.b> mapB;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        DisplayCard card2;
        Map<String, com.disney.wdpro.payments.models.b> mapD;
        LinearLayout linearLayout3;
        LinearLayout linearLayout4;
        v30.c cVar = this.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        double orderAmount = cVar.getOrderAmount();
        np.l lVar = get_binding();
        int childCount = (lVar == null || (linearLayout4 = lVar.storedValueCardContainer) == null) ? 0 : linearLayout4.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            np.l lVar2 = get_binding();
            View childAt = (lVar2 == null || (linearLayout3 = lVar2.storedValueCardContainer) == null) ? null : linearLayout3.getChildAt(i2);
            StoredValueSummaryView storedValueSummaryView = childAt instanceof StoredValueSummaryView ? (StoredValueSummaryView) childAt : null;
            if (processedCards != null) {
                if (storedValueSummaryView != null && (card2 = storedValueSummaryView.getCard()) != null) {
                    Map<String, com.disney.wdpro.payments.models.b> mapA = processedCards.a();
                    if (mapA == null || !mapA.containsKey(card2.getDetails().o())) {
                        Map<String, com.disney.wdpro.payments.models.b> mapB2 = processedCards.b();
                        if ((mapB2 != null && mapB2.containsKey(card2.getDetails().o())) || ((mapD = processedCards.d()) != null && mapD.containsKey(card2.getDetails().o()))) {
                            card2.v(true);
                            storedValueSummaryView.I(card2.getIssuer());
                        }
                    } else {
                        orderAmount = t30.k.c(orderAmount - card2.getAppliedAmount(), 2);
                        storedValueSummaryView.D();
                        card2.v(false);
                        v30.c cVar2 = this.viewModel;
                        if (cVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar2 = null;
                        }
                        v30.c.N0(cVar2, card2, false, 2, null);
                        v30.c cVar3 = this.viewModel;
                        if (cVar3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar3 = null;
                        }
                        cVar3.O(card2);
                        this.canModifyPrice = false;
                        b bVar = this.onPaymentCheckoutNavigationListener;
                        if (bVar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            bVar = null;
                        }
                        bVar.g(this.canModifyPrice);
                        this.wasCreditDeclined = false;
                    }
                }
                v30.c cVar4 = this.viewModel;
                if (cVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    cVar4 = null;
                }
                v30.c.Companion companionB0 = cVar4.b0();
                v30.c cVar5 = this.viewModel;
                if (cVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    cVar5 = null;
                }
                k4(companionB0, (List) cVar5.i0().getValue());
            }
        }
        np.l lVar3 = get_binding();
        int childCount2 = (lVar3 == null || (linearLayout2 = lVar3.creditCardContainer) == null) ? 0 : linearLayout2.getChildCount();
        for (int i3 = 0; i3 < childCount2; i3++) {
            if (processedCards != null) {
                np.l lVar4 = get_binding();
                View childAt2 = (lVar4 == null || (linearLayout = lVar4.creditCardContainer) == null) ? null : linearLayout.getChildAt(i3);
                CreditCardSummaryView creditCardSummaryView = childAt2 instanceof CreditCardSummaryView ? (CreditCardSummaryView) childAt2 : null;
                if (creditCardSummaryView != null && (card = creditCardSummaryView.getCard()) != null && (mapB = processedCards.b()) != null && mapB.containsKey(card.getDetails().o())) {
                    card.v(true);
                    this.wasCreditDeclined = true;
                }
            }
        }
        i3(orderAmount);
    }

    private final void F3() {
        v30.c cVar = this.viewModel;
        b bVar = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        if (cVar.A0().getValue() != null) {
            v30.c cVar2 = this.viewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar2 = null;
            }
            if (((List) cVar2.i0().getValue()) != null) {
                v30.c cVar3 = this.viewModel;
                if (cVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    cVar3 = null;
                }
                if (!v30.e.a(cVar3)) {
                    Map<String, String> map = this.analyticsContextMap;
                    b bVar2 = this.onPaymentCheckoutNavigationListener;
                    if (bVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        bVar2 = null;
                    }
                    g0.G(map, bVar2, "GC");
                }
                v30.c cVar4 = this.viewModel;
                if (cVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    cVar4 = null;
                }
                if (v30.e.b(cVar4)) {
                    return;
                }
                Map<String, String> map2 = this.analyticsContextMap;
                b bVar3 = this.onPaymentCheckoutNavigationListener;
                if (bVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                } else {
                    bVar = bVar3;
                }
                g0.G(map2, bVar, "RC");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G3(k kVar, boolean z) {
        if (z) {
            return;
        }
        kVar.b4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H3(k kVar, DisplayCard displayCard) throws ParseException {
        if (displayCard != null) {
            v30.c cVar = kVar.viewModel;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar = null;
            }
            if (cVar.getSessionLoaded() && t30.e.INSTANCE.x().e()) {
                p3(kVar, displayCard, false, 2, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I3(k kVar, Throwable th) {
        Loader loader;
        if (th != null) {
            LogInstrumentation.e("Payment Loading", "Error setting up the payment sheet", th);
            np.l lVar = kVar.get_binding();
            if (lVar != null && (loader = lVar.loadingCardSpinner) != null) {
                loader.setVisibility(8);
            }
            b bVar = kVar.onPaymentCheckoutNavigationListener;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                bVar = null;
            }
            bVar.f(false, th);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Bundle arguments = kVar.getArguments();
            linkedHashMap.put("SESSION_TOKEN", arguments != null ? arguments.getString("token") : null);
            Bundle arguments2 = kVar.getArguments();
            linkedHashMap.put("CLIENT_ID", arguments2 != null ? arguments2.getString("clientId") : null);
            ((com.disney.wdpro.commons.f) kVar).crashHelper.recordCustomEvent("Failed to Initialize", "getSession failure", linkedHashMap);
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
    public static final Unit J3(k kVar, Boolean bool) {
        b bVar;
        ArrayList arrayList;
        v30.c cVar;
        com.disney.wdpro.payments.models.n nVar;
        g30.c cVarC;
        b bVar2;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            v30.c cVar2 = kVar.viewModel;
            b bVar3 = null;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar2 = null;
            }
            List<BasicCardDetails> listT = cVar2.T();
            if (!Intrinsics.areEqual(bool, Boolean.valueOf(kVar.prevReadyState)) || !Intrinsics.areEqual(listT, kVar.previousCards) || kVar.wasPriceUpdated) {
                kVar.wasPriceUpdated = false;
                v30.c cVar3 = kVar.viewModel;
                if (cVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    cVar3 = null;
                }
                if (cVar3.getShowWallet()) {
                    v30.c cVar4 = kVar.viewModel;
                    if (cVar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        cVar4 = null;
                    }
                    if (!cVar4.s0().isEmpty()) {
                        bVar2 = kVar.onPaymentCheckoutNavigationListener;
                        if (bVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        } else {
                            bVar3 = bVar2;
                        }
                        bVar3.e(false, CollectionsKt.emptyList());
                    } else if (kVar.b3()) {
                        bVar2 = kVar.onPaymentCheckoutNavigationListener;
                        if (bVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        } else {
                            bVar3 = bVar2;
                        }
                        bVar3.e(false, CollectionsKt.emptyList());
                    } else {
                        bVar = kVar.onPaymentCheckoutNavigationListener;
                        if (bVar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            bVar = null;
                        }
                        boolean zBooleanValue2 = bool.booleanValue();
                        arrayList = new ArrayList();
                        for (Object obj : listT) {
                            if (t30.k.a(Double.valueOf(((BasicCardDetails) obj).getAppliedAmount()))) {
                                cVar = kVar.viewModel;
                                if (cVar == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    cVar = null;
                                }
                                nVar = (com.disney.wdpro.payments.models.n) cVar.A0().getValue();
                                if (nVar != null) {
                                    cVarC = nVar.c();
                                } else {
                                    cVarC = null;
                                }
                                if (cVarC == g30.c.VALIDATE_CARD) {
                                }
                            }
                            arrayList.add(obj);
                        }
                        bVar.e(zBooleanValue2, arrayList);
                    }
                } else if (kVar.b3()) {
                    bVar2 = kVar.onPaymentCheckoutNavigationListener;
                    if (bVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    } else {
                        bVar3 = bVar2;
                    }
                    bVar3.e(false, CollectionsKt.emptyList());
                } else {
                    bVar = kVar.onPaymentCheckoutNavigationListener;
                    if (bVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        bVar = null;
                    }
                    boolean zBooleanValue3 = bool.booleanValue();
                    arrayList = new ArrayList();
                    while (r6.hasNext()) {
                        if (t30.k.a(Double.valueOf(((BasicCardDetails) obj).getAppliedAmount()))) {
                            cVar = kVar.viewModel;
                            if (cVar == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                cVar = null;
                            }
                            nVar = (com.disney.wdpro.payments.models.n) cVar.A0().getValue();
                            if (nVar != null) {
                                cVarC = nVar.c();
                            } else {
                                cVarC = null;
                            }
                            if (cVarC == g30.c.VALIDATE_CARD) {
                            }
                        }
                        arrayList.add(obj);
                    }
                    bVar.e(zBooleanValue3, arrayList);
                }
            }
            kVar.prevReadyState = bool.booleanValue();
            kVar.previousCards = listT;
            if (zBooleanValue) {
                kVar.hideKeyboard();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K3(k kVar, View view) {
        b bVar = kVar.onPaymentCheckoutNavigationListener;
        v30.c cVar = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            bVar = null;
        }
        bVar.o(n30.c.AddCardManually);
        t30.e.INSTANCE.Y();
        kVar.dvicRadioSelected = false;
        v30.c cVar2 = kVar.viewModel;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            cVar = cVar2;
        }
        cVar.t1(false);
        kVar.m4(true);
        kVar.U3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L3(k kVar, View view) {
        b bVar = kVar.onPaymentCheckoutNavigationListener;
        v30.c cVar = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            bVar = null;
        }
        bVar.o(n30.c.AddDisneyCard);
        t30.e.INSTANCE.Y();
        kVar.Y3(false);
        v30.c cVar2 = kVar.viewModel;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar2 = null;
        }
        if (!v30.e.a(cVar2)) {
            kVar.X3(g30.a.REWARDS_CARD, true);
            return;
        }
        v30.c cVar3 = kVar.viewModel;
        if (cVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            cVar = cVar3;
        }
        if (v30.e.b(cVar)) {
            kVar.V3();
        } else {
            kVar.X3(g30.a.GIFT_CARD, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean M3(k kVar, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return true;
        }
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        if (rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            return true;
        }
        view.clearFocus();
        kVar.e3();
        androidx.fragment.app.r activity = kVar.getActivity();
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
    public static final Unit N3(k kVar, com.disney.wdpro.payments.models.m mVar) {
        Map<String, com.disney.wdpro.payments.models.b> mapD;
        Error errorB;
        b bVar;
        String message;
        v30.c cVar;
        v30.c cVar2;
        b bVar2;
        v30.c cVar3;
        b bVar3;
        Map<String, com.disney.wdpro.payments.models.b> mapD2;
        Error errorB2;
        b bVar4;
        String message2;
        v30.c cVar4;
        v30.c cVar5;
        b bVar5;
        v30.c cVar6;
        Map<String, com.disney.wdpro.payments.models.b> mapB;
        if (mVar != null) {
            Object obj = mVar.c().get("code");
            boolean zAreEqual = obj != null ? Intrinsics.areEqual(obj, Double.valueOf(1.0d)) : false;
            kVar.f3(true);
            b bVar6 = null;
            if ((mVar.b() == null || (mapB = mVar.b()) == null || mapB.isEmpty()) && (mVar.d() == null || (mapD = mVar.d()) == null || mapD.isEmpty())) {
                CreditCardSummaryView creditCardSummaryView = kVar.stagedCardView;
                if (creditCardSummaryView != null) {
                    CreditCardSummaryView.p(creditCardSummaryView, false, 1, null);
                }
                b bVar7 = kVar.onPaymentCheckoutNavigationListener;
                if (bVar7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    bVar7 = null;
                }
                bVar7.d(true, mVar, null, !zAreEqual);
                Map<String, String> map = kVar.analyticsContextMap;
                v30.c cVar7 = kVar.viewModel;
                if (cVar7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    cVar7 = null;
                }
                int size = cVar7.r0().size();
                b bVar8 = kVar.onPaymentCheckoutNavigationListener;
                if (bVar8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                } else {
                    bVar6 = bVar8;
                }
                g0.D(map, size, bVar6);
            } else {
                if (mVar.b() != null) {
                    Map<String, com.disney.wdpro.payments.models.b> mapB2 = mVar.b();
                    Intrinsics.checkNotNullExpressionValue(mapB2, "getDeclined(...)");
                    if (mapB2.isEmpty()) {
                        if (mVar.d() != null) {
                            mapD2 = mVar.d();
                            Intrinsics.checkNotNullExpressionValue(mapD2, "getFailed(...)");
                            if (!mapD2.isEmpty()) {
                                kVar.E3(mVar);
                                errorB2 = x.b(new r30.c(null, null, 3, null), mVar, null);
                                if (errorB2 == null) {
                                    r30.c cVar8 = new r30.c(null, null, 3, null);
                                    Context context = kVar.getContext();
                                    cVar6 = kVar.viewModel;
                                    if (cVar6 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                        cVar6 = null;
                                    }
                                    errorB2 = x.a(cVar8, context, mVar, cVar6.r0(), null);
                                }
                                Map<String, String> map2 = kVar.analyticsContextMap;
                                bVar4 = kVar.onPaymentCheckoutNavigationListener;
                                if (bVar4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                                    bVar4 = null;
                                }
                                if (errorB2 != null) {
                                    message2 = errorB2.getMessage();
                                } else {
                                    message2 = null;
                                }
                                cVar4 = kVar.viewModel;
                                if (cVar4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    cVar4 = null;
                                }
                                int size2 = cVar4.r0().size();
                                cVar5 = kVar.viewModel;
                                if (cVar5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    cVar5 = null;
                                }
                                String strU0 = cVar5.u0(zAreEqual, kVar.wasCreditDeclined);
                                g0.J(map2, bVar4, message2, size2, strU0 != null ? strU0 : "500");
                                bVar5 = kVar.onPaymentCheckoutNavigationListener;
                                if (bVar5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                                } else {
                                    bVar6 = bVar5;
                                }
                                bVar6.d(false, mVar, errorB2, !zAreEqual);
                            }
                        }
                        if (!zAreEqual && mVar.c() != null) {
                            kVar.canModifyPrice = false;
                            bVar3 = kVar.onPaymentCheckoutNavigationListener;
                            if (bVar3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                                bVar3 = null;
                            }
                            bVar3.g(false);
                        }
                        errorB = x.b(new r30.c(null, null, 3, null), mVar, null);
                        if (errorB == null) {
                            r30.c cVar9 = new r30.c(null, null, 3, null);
                            Context context2 = kVar.getContext();
                            cVar3 = kVar.viewModel;
                            if (cVar3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                cVar3 = null;
                            }
                            errorB = x.a(cVar9, context2, mVar, cVar3.r0(), null);
                        }
                        Map<String, String> map3 = kVar.analyticsContextMap;
                        bVar = kVar.onPaymentCheckoutNavigationListener;
                        if (bVar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            bVar = null;
                        }
                        if (errorB != null) {
                            message = errorB.getMessage();
                        } else {
                            message = null;
                        }
                        cVar = kVar.viewModel;
                        if (cVar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar = null;
                        }
                        int size3 = cVar.r0().size();
                        cVar2 = kVar.viewModel;
                        if (cVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar2 = null;
                        }
                        String strU1 = cVar2.u0(zAreEqual, kVar.wasCreditDeclined);
                        g0.J(map3, bVar, message, size3, strU1 != null ? strU1 : "500");
                        bVar2 = kVar.onPaymentCheckoutNavigationListener;
                        if (bVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        } else {
                            bVar6 = bVar2;
                        }
                        bVar6.d(false, mVar, errorB, !zAreEqual);
                    } else {
                        kVar.E3(mVar);
                        errorB2 = x.b(new r30.c(null, null, 3, null), mVar, null);
                        if (errorB2 == null) {
                            r30.c cVar10 = new r30.c(null, null, 3, null);
                            Context context3 = kVar.getContext();
                            cVar6 = kVar.viewModel;
                            if (cVar6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                cVar6 = null;
                            }
                            errorB2 = x.a(cVar10, context3, mVar, cVar6.r0(), null);
                        }
                        Map<String, String> map4 = kVar.analyticsContextMap;
                        bVar4 = kVar.onPaymentCheckoutNavigationListener;
                        if (bVar4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            bVar4 = null;
                        }
                        if (errorB2 != null) {
                            message2 = errorB2.getMessage();
                        } else {
                            message2 = null;
                        }
                        cVar4 = kVar.viewModel;
                        if (cVar4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar4 = null;
                        }
                        int size4 = cVar4.r0().size();
                        cVar5 = kVar.viewModel;
                        if (cVar5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar5 = null;
                        }
                        String strU2 = cVar5.u0(zAreEqual, kVar.wasCreditDeclined);
                        g0.J(map4, bVar4, message2, size4, strU2 != null ? strU2 : "500");
                        bVar5 = kVar.onPaymentCheckoutNavigationListener;
                        if (bVar5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        } else {
                            bVar6 = bVar5;
                        }
                        bVar6.d(false, mVar, errorB2, !zAreEqual);
                    }
                } else {
                    if (mVar.d() != null) {
                        mapD2 = mVar.d();
                        Intrinsics.checkNotNullExpressionValue(mapD2, "getFailed(...)");
                        if (!mapD2.isEmpty()) {
                            kVar.E3(mVar);
                            errorB2 = x.b(new r30.c(null, null, 3, null), mVar, null);
                            if (errorB2 == null) {
                                r30.c cVar11 = new r30.c(null, null, 3, null);
                                Context context4 = kVar.getContext();
                                cVar6 = kVar.viewModel;
                                if (cVar6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    cVar6 = null;
                                }
                                errorB2 = x.a(cVar11, context4, mVar, cVar6.r0(), null);
                            }
                            Map<String, String> map5 = kVar.analyticsContextMap;
                            bVar4 = kVar.onPaymentCheckoutNavigationListener;
                            if (bVar4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                                bVar4 = null;
                            }
                            if (errorB2 != null) {
                                message2 = errorB2.getMessage();
                            } else {
                                message2 = null;
                            }
                            cVar4 = kVar.viewModel;
                            if (cVar4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                cVar4 = null;
                            }
                            int size5 = cVar4.r0().size();
                            cVar5 = kVar.viewModel;
                            if (cVar5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                cVar5 = null;
                            }
                            String strU3 = cVar5.u0(zAreEqual, kVar.wasCreditDeclined);
                            g0.J(map5, bVar4, message2, size5, strU3 != null ? strU3 : "500");
                            bVar5 = kVar.onPaymentCheckoutNavigationListener;
                            if (bVar5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            } else {
                                bVar6 = bVar5;
                            }
                            bVar6.d(false, mVar, errorB2, !zAreEqual);
                        }
                    }
                    if (!zAreEqual) {
                        kVar.canModifyPrice = false;
                        bVar3 = kVar.onPaymentCheckoutNavigationListener;
                        if (bVar3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            bVar3 = null;
                        }
                        bVar3.g(false);
                    }
                    errorB = x.b(new r30.c(null, null, 3, null), mVar, null);
                    if (errorB == null) {
                        r30.c cVar12 = new r30.c(null, null, 3, null);
                        Context context5 = kVar.getContext();
                        cVar3 = kVar.viewModel;
                        if (cVar3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar3 = null;
                        }
                        errorB = x.a(cVar12, context5, mVar, cVar3.r0(), null);
                    }
                    Map<String, String> map6 = kVar.analyticsContextMap;
                    bVar = kVar.onPaymentCheckoutNavigationListener;
                    if (bVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        bVar = null;
                    }
                    if (errorB != null) {
                        message = errorB.getMessage();
                    } else {
                        message = null;
                    }
                    cVar = kVar.viewModel;
                    if (cVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        cVar = null;
                    }
                    int size6 = cVar.r0().size();
                    cVar2 = kVar.viewModel;
                    if (cVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        cVar2 = null;
                    }
                    String strU4 = cVar2.u0(zAreEqual, kVar.wasCreditDeclined);
                    g0.J(map6, bVar, message, size6, strU4 != null ? strU4 : "500");
                    bVar2 = kVar.onPaymentCheckoutNavigationListener;
                    if (bVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    } else {
                        bVar6 = bVar2;
                    }
                    bVar6.d(false, mVar, errorB, !zAreEqual);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O3(k kVar, Throwable th) {
        v30.c cVar = kVar.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        if (!cVar.getSessionLoaded() || th == null) {
            return;
        }
        v30.c cVar2 = kVar.viewModel;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar2 = null;
        }
        cVar2.r1(true);
        kVar.f3(false);
        kVar.canModifyPrice = false;
        b bVar = kVar.onPaymentCheckoutNavigationListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            bVar = null;
        }
        bVar.g(false);
        Map<String, String> map = kVar.analyticsContextMap;
        b bVar2 = kVar.onPaymentCheckoutNavigationListener;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            bVar2 = null;
        }
        Error error = new Error();
        Context context = kVar.getContext();
        com.disney.wdpro.payments.models.m mVar = (com.disney.wdpro.payments.models.m) new r0().getValue();
        v30.c cVar3 = kVar.viewModel;
        if (cVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar3 = null;
        }
        Error errorA = x.a(error, context, mVar, cVar3.r0(), th);
        String message = errorA != null ? errorA.getMessage() : null;
        v30.c cVar4 = kVar.viewModel;
        if (cVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar4 = null;
        }
        int size = cVar4.r0().size();
        v30.c cVar5 = kVar.viewModel;
        if (cVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar5 = null;
        }
        g0.J(map, bVar2, message, size, cVar5.getErrorCodeFromBackend());
        b bVar3 = kVar.onPaymentCheckoutNavigationListener;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            bVar3 = null;
        }
        Error error2 = new Error();
        Context context2 = kVar.getContext();
        com.disney.wdpro.payments.models.m mVar2 = (com.disney.wdpro.payments.models.m) new r0().getValue();
        v30.c cVar6 = kVar.viewModel;
        if (cVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar6 = null;
        }
        bVar3.d(false, null, x.a(error2, context2, mVar2, cVar6.r0(), th), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P3(k kVar, com.disney.wdpro.payments.models.n nVar) {
        v30.c cVar = kVar.viewModel;
        b bVar = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        if (!cVar.getSessionLoaded()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Bundle arguments = kVar.getArguments();
            linkedHashMap.put("SESSION_TOKEN", arguments != null ? arguments.getString("token") : null);
            Bundle arguments2 = kVar.getArguments();
            linkedHashMap.put("CLIENT_ID", arguments2 != null ? arguments2.getString("clientId") : null);
            ((com.disney.wdpro.commons.f) kVar).crashHelper.recordCustomEvent("Failed to Initialize", "getSession failure", linkedHashMap);
            return;
        }
        Intrinsics.checkNotNull(nVar);
        kVar.k3(nVar);
        kVar.c3();
        kVar.p4();
        kVar.canModifyPrice = true;
        if (t30.e.INSTANCE.G()) {
            kVar.j3();
        }
        b bVar2 = kVar.onPaymentCheckoutNavigationListener;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            bVar2 = null;
        }
        bVar2.f(true, null);
        b bVar3 = kVar.onPaymentCheckoutNavigationListener;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
        } else {
            bVar = bVar3;
        }
        bVar.g(kVar.canModifyPrice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit Q3(k kVar, Double d2) throws NoWhenBranchMatchedException, IOException {
        v30.c cVar = kVar.viewModel;
        v30.c cVar2 = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        if (cVar.getSessionLoaded()) {
            v30.c cVar3 = kVar.viewModel;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                cVar2 = cVar3;
            }
            if (cVar2.y0().getValue() != null) {
                kVar.wasPriceUpdated = true;
                kVar.a3();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R3(k kVar, List list) throws ParseException {
        v30.c cVar = kVar.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        if (cVar.getSessionLoaded()) {
            kVar.l3(list);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S3(k kVar, List list) {
        v30.c cVar = kVar.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        if (cVar.getSessionLoaded()) {
            kVar.D3(list);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit T3(k kVar, List list) throws NoWhenBranchMatchedException, IOException {
        v30.c cVar = kVar.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        if (cVar.getSessionLoaded()) {
            w3(kVar, list, false, 2, null);
        }
        return Unit.INSTANCE;
    }

    private final void U3() {
        if (!this.isNestedFlow) {
            v30.c cVar = this.viewModel;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar = null;
            }
            com.disney.wdpro.payments.models.n nVar = (com.disney.wdpro.payments.models.n) cVar.A0().getValue();
            if (nVar != null) {
                AddCreditCardActivity.Companion aVar = AddCreditCardActivity.INSTANCE;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                startActivityForResult(aVar.a(contextRequireContext, nVar), 626, (Bundle) null);
                return;
            }
            return;
        }
        v30.c cVar2 = this.viewModel;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar2 = null;
        }
        com.disney.wdpro.payments.models.n nVar2 = (com.disney.wdpro.payments.models.n) cVar2.A0().getValue();
        if (nVar2 != null) {
            b bVar = this.onPaymentCheckoutNavigationListener;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                bVar = null;
            }
            b.m2(bVar, nVar2, null, 2, null);
        }
    }

    private final void V3() {
        b bVar = null;
        if (!this.isNestedFlow) {
            Map<String, String> map = this.analyticsContextMap;
            n30.c cVar = n30.c.disneycardadd;
            b bVar2 = this.onPaymentCheckoutNavigationListener;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                bVar2 = null;
            }
            g0.t(map, cVar, bVar2);
            AddStoredValueActivity.Companion aVar = AddStoredValueActivity.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Map<String, String> map2 = this.images;
            if (map2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("images");
                map2 = null;
            }
            startActivityForResult(aVar.a(contextRequireContext, map2, this.analyticsService), 2319, (Bundle) null);
            return;
        }
        b bVar3 = this.onPaymentCheckoutNavigationListener;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            bVar3 = null;
        }
        Map<String, String> map3 = this.images;
        if (map3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("images");
            map3 = null;
        }
        bVar3.t0(map3);
        Map<String, String> map4 = this.analyticsContextMap;
        n30.c cVar2 = n30.c.disneycardadd;
        b bVar4 = this.onPaymentCheckoutNavigationListener;
        if (bVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
        } else {
            bVar = bVar4;
        }
        g0.t(map4, cVar2, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W3(DisplayCard card) {
        b bVar = null;
        if (!this.isNestedFlow) {
            v30.c cVar = this.viewModel;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar = null;
            }
            if (((com.disney.wdpro.payments.models.n) cVar.A0().getValue()) != null) {
                card.getDetails().j(card.getIsCardOnFile() || card.getDetails().f());
                AddCreditCardActivity.Companion aVar = AddCreditCardActivity.INSTANCE;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                startActivityForResult(aVar.c(contextRequireContext, card, true), 626, (Bundle) null);
                return;
            }
            return;
        }
        v30.c cVar2 = this.viewModel;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar2 = null;
        }
        com.disney.wdpro.payments.models.n nVar = (com.disney.wdpro.payments.models.n) cVar2.A0().getValue();
        if (nVar != null) {
            b bVar2 = this.onPaymentCheckoutNavigationListener;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            } else {
                bVar = bVar2;
            }
            bVar.M(nVar, card);
        }
    }

    public static /* synthetic */ void Z3(k kVar, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        kVar.Y3(z);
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
    public final void a3() throws NoWhenBranchMatchedException, IOException {
        LinearLayout linearLayout;
        np.l lVar;
        np.l lVar2;
        np.l lVar3;
        TextView textView;
        TextView textView2;
        LinearLayout linearLayout2;
        v30.c cVar;
        List list;
        List list2;
        Iterator it;
        np.l lVar4;
        np.l lVar5;
        np.l lVar6;
        TextView textView3;
        TextView textView4;
        v30.c cVar2;
        String strD;
        LinearLayout linearLayout3;
        TextView textView5;
        TextView textView6;
        TextView textView7;
        LinearLayout linearLayout4;
        TextView textView8;
        LinearLayout linearLayout5;
        LinearLayout linearLayout6;
        LinearLayout linearLayout7;
        v30.c cVar3 = this.viewModel;
        if (cVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar3 = null;
        }
        v30.c.Companion companionB0 = cVar3.b0();
        if (companionB0.b() > 0 || companionB0.c() > 0) {
            np.l lVar7 = get_binding();
            if (lVar7 != null && (linearLayout5 = lVar7.appliedBalanceSummaryLayout) != null) {
                linearLayout5.setVisibility(0);
            }
            np.l lVar8 = get_binding();
            if (lVar8 != null && (textView8 = lVar8.appliedBalanceAmountText) != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                v30.c cVar4 = this.viewModel;
                if (cVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    cVar4 = null;
                }
                Double dH0 = cVar4.H0();
                String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dH0 != null ? dH0.doubleValue() : 0.0d)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView8.setText("$" + str);
            }
            v30.c cVar5 = this.viewModel;
            if (cVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar5 = null;
            }
            List<DisplayCard> listEmptyList = (List) cVar5.i0().getValue();
            v30.c cVar6 = this.viewModel;
            if (cVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar6 = null;
            }
            double orderAmount = cVar6.getOrderAmount();
            v30.c cVar7 = this.viewModel;
            if (cVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar7 = null;
            }
            Double dH1 = cVar7.H0();
            double dC = t30.k.c(orderAmount - (dH1 != null ? dH1.doubleValue() : 0.0d), 2);
            List<DisplayCard> list3 = listEmptyList;
            if (list3 == null || list3.isEmpty()) {
                np.l lVar9 = get_binding();
                if (lVar9 != null && (linearLayout = lVar9.remainingBalanceSummaryLayout) != null) {
                    linearLayout.setVisibility(8);
                }
                l4(true);
                n4(this, false, 1, null);
            } else if (t30.k.a(Double.valueOf(dC))) {
                np.l lVar10 = get_binding();
                if (lVar10 != null && (linearLayout4 = lVar10.remainingBalanceSummaryLayout) != null) {
                    linearLayout4.setVisibility(0);
                }
                np.l lVar11 = get_binding();
                if (lVar11 != null && (textView7 = lVar11.remainingBalanceSummaryText) != null) {
                    Context contextRequireContext = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    textView7.setText(f0.d(contextRequireContext, "payment_remaining_balance_required"));
                }
                np.l lVar12 = get_binding();
                if (lVar12 != null && (textView6 = lVar12.remainingBalanceAmountText) != null) {
                    textView6.setVisibility(0);
                }
                np.l lVar13 = get_binding();
                if (lVar13 != null && (textView5 = lVar13.remainingBalanceAmountText) != null) {
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                    String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dC)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    textView5.setText("$" + str2);
                }
                l4(true);
                n4(this, false, 1, null);
            } else if (t30.e.INSTANCE.x().l()) {
                v30.c cVar8 = this.viewModel;
                if (cVar8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    cVar8 = null;
                }
                List list4 = (List) cVar8.i0().getValue();
                if (list4 != null) {
                    List list5 = list4;
                    if ((list5 instanceof Collection) && list5.isEmpty()) {
                        if (t30.e.INSTANCE.x().p()) {
                            cVar = this.viewModel;
                            if (cVar == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                cVar = null;
                            }
                            list = (List) cVar.i0().getValue();
                            if (list != null) {
                                list2 = list;
                                if (list2 instanceof Collection) {
                                    it = list2.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (((DisplayCard) it.next()).getIssuer() == g30.b.SV) {
                                            }
                                        }
                                    }
                                } else {
                                    it = list2.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (((DisplayCard) it.next()).getIssuer() == g30.b.SV) {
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
                            textView2.setText(f0.d(contextRequireContext2, "payment_remaining_balance_none_required"));
                        }
                        lVar3 = get_binding();
                        if (lVar3 != null) {
                            textView.setVisibility(8);
                        }
                        l4(false);
                    } else {
                        Iterator it2 = list5.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                if (t30.e.INSTANCE.x().p()) {
                                    cVar = this.viewModel;
                                    if (cVar == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                        cVar = null;
                                    }
                                    list = (List) cVar.i0().getValue();
                                    if (list != null) {
                                        list2 = list;
                                        if (list2 instanceof Collection) {
                                            it = list2.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    if (((DisplayCard) it.next()).getIssuer() == g30.b.SV) {
                                                    }
                                                }
                                            }
                                        } else {
                                            it = list2.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    if (((DisplayCard) it.next()).getIssuer() == g30.b.SV) {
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
                                    textView2.setText(f0.d(contextRequireContext3, "payment_remaining_balance_none_required"));
                                }
                                lVar3 = get_binding();
                                if (lVar3 != null) {
                                    textView.setVisibility(8);
                                }
                                l4(false);
                            } else if (((DisplayCard) it2.next()).getIssuer() == g30.b.GC) {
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
                    cVar2 = this.viewModel;
                    if (cVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        cVar2 = null;
                    }
                    if (cVar2.s0().isEmpty()) {
                        Context contextRequireContext4 = requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
                        strD = f0.d(contextRequireContext4, "payment_remaining_balance_backup_required");
                    } else {
                        Context contextRequireContext5 = requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
                        strD = f0.d(contextRequireContext5, "payment_remaining_balance_none_required");
                    }
                    textView4.setText(strD);
                }
                lVar6 = get_binding();
                if (lVar6 != null) {
                    textView3.setVisibility(8);
                }
                l4(true);
                n4(this, false, 1, null);
            } else {
                if (t30.e.INSTANCE.x().p()) {
                    cVar = this.viewModel;
                    if (cVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        cVar = null;
                    }
                    list = (List) cVar.i0().getValue();
                    if (list != null) {
                        list2 = list;
                        if ((list2 instanceof Collection) || !list2.isEmpty()) {
                            it = list2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((DisplayCard) it.next()).getIssuer() == g30.b.SV) {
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
                        cVar2 = this.viewModel;
                        if (cVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar2 = null;
                        }
                        if (cVar2.s0().isEmpty()) {
                            Context contextRequireContext6 = requireContext();
                            Intrinsics.checkNotNullExpressionValue(contextRequireContext6, "requireContext(...)");
                            strD = f0.d(contextRequireContext6, "payment_remaining_balance_backup_required");
                        } else {
                            Context contextRequireContext7 = requireContext();
                            Intrinsics.checkNotNullExpressionValue(contextRequireContext7, "requireContext(...)");
                            strD = f0.d(contextRequireContext7, "payment_remaining_balance_none_required");
                        }
                        textView4.setText(strD);
                    }
                    lVar6 = get_binding();
                    if (lVar6 != null && (textView3 = lVar6.remainingBalanceAmountText) != null) {
                        textView3.setVisibility(8);
                    }
                    l4(true);
                    n4(this, false, 1, null);
                }
                lVar = get_binding();
                if (lVar != null && (linearLayout2 = lVar.remainingBalanceSummaryLayout) != null) {
                    linearLayout2.setVisibility(0);
                }
                lVar2 = get_binding();
                if (lVar2 != null && (textView2 = lVar2.remainingBalanceSummaryText) != null) {
                    Context contextRequireContext8 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext8, "requireContext(...)");
                    textView2.setText(f0.d(contextRequireContext8, "payment_remaining_balance_none_required"));
                }
                lVar3 = get_binding();
                if (lVar3 != null && (textView = lVar3.remainingBalanceAmountText) != null) {
                    textView.setVisibility(8);
                }
                l4(false);
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            v3(listEmptyList, false);
            h4();
        } else {
            np.l lVar14 = get_binding();
            if (lVar14 != null && (linearLayout7 = lVar14.appliedBalanceSummaryLayout) != null) {
                linearLayout7.setVisibility(8);
            }
            np.l lVar15 = get_binding();
            if (lVar15 != null && (linearLayout6 = lVar15.remainingBalanceSummaryLayout) != null) {
                linearLayout6.setVisibility(8);
            }
            l4(true);
            n4(this, false, 1, null);
        }
        d3();
    }

    private final void a4() {
        np.l lVar;
        TextView textView;
        TextView textView2;
        TextView textView3;
        DpayHyperionCheckBox dpayHyperionCheckBox;
        np.l lVar2 = get_binding();
        if (lVar2 != null && (dpayHyperionCheckBox = lVar2.dvicSaveToProfile) != null) {
            t30.e.INSTANCE.p();
            dpayHyperionCheckBox.setText(null);
        }
        np.l lVar3 = get_binding();
        if (lVar3 != null && (textView3 = lVar3.dvicSaveCardToProfileHint) != null) {
            t30.e.INSTANCE.p();
            textView3.setText((CharSequence) null);
        }
        np.l lVar4 = get_binding();
        if (lVar4 != null && (textView2 = lVar4.dvicSaveCardToProfileDisclaimer) != null) {
            t30.e.INSTANCE.p();
            textView2.setText((CharSequence) null);
        }
        String strD = t30.e.INSTANCE.D();
        if (strD == null || (lVar = get_binding()) == null || (textView = lVar.dvicSaveCardToProfileTnC) == null) {
            return;
        }
        textView.setText(Html.fromHtml(strD, 0));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setVisibility(0);
    }

    private final boolean b3() {
        LinearLayout linearLayout;
        np.l lVar = get_binding();
        if (lVar == null || (linearLayout = lVar.storedValueCardContainer) == null) {
            return false;
        }
        int childCount = linearLayout.getChildCount();
        boolean z = false;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = linearLayout.getChildAt(i2);
            StoredValueSummaryView storedValueSummaryView = childAt instanceof StoredValueSummaryView ? (StoredValueSummaryView) childAt : null;
            if (storedValueSummaryView != null && storedValueSummaryView.getShouldFocusOnCVV()) {
                z = true;
            }
        }
        return z;
    }

    private final void b4() {
        LinearLayout linearLayout;
        View focusedChild;
        LinearLayout linearLayout2;
        View focusedChild2;
        np.l lVar = get_binding();
        if (lVar != null && (linearLayout2 = lVar.creditCardContainer) != null && (focusedChild2 = linearLayout2.getFocusedChild()) != null) {
            CreditCardSummaryView creditCardSummaryView = focusedChild2 instanceof CreditCardSummaryView ? (CreditCardSummaryView) focusedChild2 : null;
            if (creditCardSummaryView != null) {
                creditCardSummaryView.t();
            }
        }
        np.l lVar2 = get_binding();
        if (lVar2 == null || (linearLayout = lVar2.storedValueCardContainer) == null || (focusedChild = linearLayout.getFocusedChild()) == null) {
            return;
        }
        StoredValueSummaryView storedValueSummaryView = focusedChild instanceof StoredValueSummaryView ? (StoredValueSummaryView) focusedChild : null;
        if (storedValueSummaryView != null) {
            storedValueSummaryView.E();
        }
    }

    private final void c3() {
        np.l lVar = get_binding();
        if (lVar != null) {
            lVar.storedValueSummaryDescription.setText(f0.f(this, "payment_stored_value_summary_description"));
            lVar.appliedBalanceSummaryText.setText(f0.f(this, "payment_applied_balance_label"));
            lVar.appliedBalanceAmountText.setText(f0.f(this, "payment_remaining_balance_amount"));
            lVar.addStoredValueCardButton.setText(f0.f(this, "payment_stored_value_add_a_card"));
            lVar.remainingBalanceSummaryText.setText(f0.f(this, "payment_remaining_balance_required"));
            lVar.remainingBalanceAmountText.setText(f0.f(this, "payment_remaining_balance_amount"));
            lVar.dvicRadioButton.setText(f0.k(this, "payment_save_dvic_hmtl_header", new Object[0]));
            lVar.dvicSaveToProfile.setText(f0.f(this, "payment_save_to_profile"));
            lVar.dvicSaveCardToProfileHint.setText(f0.f(this, "payment_save_card_info"));
            lVar.walletLimitPrompt.setText(f0.f(this, "payment_wallet_limit_error"));
            lVar.creditRadioButton.setText(f0.f(this, "payment_credit_header"));
            lVar.creditCardSummaryDescription.setText(f0.f(this, "payment_credit_header"));
            lVar.walletErrorMessage.setText(f0.f(this, "payment_wallet_merge_error"));
            lVar.walletPartialFailureLabel.setText(f0.f(this, "payment_reload_wallet_error_card_label"));
            lVar.walletReloadConfirmLabel.setText(f0.f(this, "payment_reload_wallet_card_label"));
            lVar.selectWalletCardLabel.setText(f0.f(this, "payment_select_wallet_card_label"));
            lVar.addCreditCardToWalletButton.setText(f0.f(this, "payment_add_header"));
            lVar.storedValueSummaryHeader.setContentDescription(f0.f(this, "payment_stored_value_summary_description"));
            lVar.disneyGiftCardIcon.setContentDescription(f0.f(this, "payment_disney_gift_card"));
            lVar.disneyRewardsCardIcon.setContentDescription(f0.f(this, "payment_rewards_card"));
            lVar.dvicRadioButton.setContentDescription(f0.f(this, "payment_dvic_radio_content_group"));
            lVar.creditRadioButton.setContentDescription(f0.f(this, "payment_cc_radio_content_group"));
            lVar.disVisaCardIconView.setContentDescription(f0.f(this, "payment_disney_visa_card"));
            lVar.visaCardIconView.setContentDescription(f0.f(this, "payment_visa_card"));
            lVar.masCardIconView.setContentDescription(f0.f(this, "payment_master_card"));
            lVar.discoverCardIconView.setContentDescription(f0.f(this, "payment_discover_card"));
            lVar.amxCardIconView.setContentDescription(f0.f(this, "payment_amex_card"));
            lVar.dinersCardIconView.setContentDescription(f0.f(this, "payment_diners_club_card"));
            lVar.jpCtyBnkCardIconView.setContentDescription(f0.f(this, "payment_jcb_card"));
            lVar.chnaUnPyCardIconView.setContentDescription(f0.f(this, "payment_credit_china_union_pay"));
            lVar.creditDvicMatchWarning.setText(Html.fromHtml(f0.f(this, "payment_dvic_wallet_match_warning_text"), 0));
            b bVar = this.onPaymentCheckoutNavigationListener;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                bVar = null;
            }
            bVar.b(f0.f(this, "payment_header"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c4(final DisplayCard card) {
        np.l lVar;
        LinearLayout linearLayout;
        t30.e eVar = t30.e.INSTANCE;
        v30.c cVar = null;
        if (eVar.F()) {
            t30.p pVar = this.deleteWarning;
            if (pVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deleteWarning");
                pVar = null;
            }
            g30.b issuer = card.getIssuer();
            g30.b bVar = g30.b.GC;
            String strF = issuer == bVar ? f0.f(this, "payment_remove_gift_card_confirmation_message") : eVar.t();
            if (card.getIssuer() != null) {
                eVar.p();
            }
            if (strF == null) {
                strF = null;
            } else if (card.getIssuer() != bVar) {
                String strN = card.getDetails().n();
                Intrinsics.checkNotNull(strN);
                strF = StringsKt.replaceFirst$default(StringsKt.replaceFirst$default(strF, "{{arg}}", strN, false, 4, (Object) null), "{{arg}}", StringsKt.replace$default(card.getDisplayNumber(), "*", "", false, 4, (Object) null), false, 4, (Object) null);
            }
            String strU = eVar.u();
            if (strU == null) {
                androidx.fragment.app.r rVarRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
                strU = f0.d(rVarRequireActivity, "payment_delete_sv_alert_title");
            }
            pVar.p(strU);
            if (strF == null) {
                androidx.fragment.app.r rVarRequireActivity2 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(rVarRequireActivity2, "requireActivity(...)");
                strF = f0.d(rVarRequireActivity2, "payment_delete_sv_alert_message");
            }
            pVar.n(strF);
            pVar.l(new Function0() { // from class: p30.z6
                public final Object invoke() {
                    return com.disney.wdpro.paymentsui.fragments.k.d4(card, this);
                }
            });
            t30.p.f(pVar, false, 1, null);
            pVar.q();
            return;
        }
        if (card.getIsCardOnFile()) {
            v30.c cVar2 = this.viewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar2 = null;
            }
            String strO = card.getDetails().o();
            Intrinsics.checkNotNullExpressionValue(strO, "getCardToken(...)");
            cVar2.f1(strO);
        }
        if (card.getIssuer() != g30.b.GC) {
            v30.c cVar3 = this.viewModel;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar3 = null;
            }
            String strO2 = card.getDetails().o();
            Intrinsics.checkNotNullExpressionValue(strO2, "getCardToken(...)");
            cVar3.m1(strO2);
        } else {
            v30.c cVar4 = this.viewModel;
            if (cVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar4 = null;
            }
            String strO3 = card.getDetails().o();
            Intrinsics.checkNotNullExpressionValue(strO3, "getCardToken(...)");
            cVar4.k1(strO3);
        }
        v30.c cVar5 = this.viewModel;
        if (cVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            cVar = cVar5;
        }
        List list = (List) cVar.j0().getValue();
        if (list == null || !list.isEmpty() || (lVar = get_binding()) == null || (linearLayout = lVar.svCardImageLayout) == null) {
            return;
        }
        linearLayout.setVisibility(0);
    }

    private final void d3() {
        v30.c cVar = this.viewModel;
        b bVar = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        if (cVar.A0().getValue() != null) {
            v30.c cVar2 = this.viewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar2 = null;
            }
            List list = (List) cVar2.i0().getValue();
            if (list == null) {
                t30.e eVar = t30.e.INSTANCE;
                if (eVar.l().b() > 0) {
                    b bVar2 = this.onPaymentCheckoutNavigationListener;
                    if (bVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    } else {
                        bVar = bVar2;
                    }
                    bVar.B(true, g30.a.GIFT_CARD);
                    return;
                }
                if (eVar.l().c() > 0) {
                    b bVar3 = this.onPaymentCheckoutNavigationListener;
                    if (bVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    } else {
                        bVar = bVar3;
                    }
                    bVar.B(true, g30.a.REWARDS_CARD);
                    return;
                }
                b bVar4 = this.onPaymentCheckoutNavigationListener;
                if (bVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    bVar4 = null;
                }
                bVar4.B(false, null);
                return;
            }
            v30.c cVar3 = this.viewModel;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar3 = null;
            }
            v30.c cVar4 = this.viewModel;
            if (cVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar4 = null;
            }
            if (t30.j.c(cVar3, list, cVar4.b0())) {
                b bVar5 = this.onPaymentCheckoutNavigationListener;
                if (bVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                } else {
                    bVar = bVar5;
                }
                bVar.B(true, g30.a.GIFT_CARD);
                return;
            }
            v30.c cVar5 = this.viewModel;
            if (cVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar5 = null;
            }
            v30.c cVar6 = this.viewModel;
            if (cVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar6 = null;
            }
            if (t30.j.d(cVar5, list, cVar6.b0())) {
                b bVar6 = this.onPaymentCheckoutNavigationListener;
                if (bVar6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                } else {
                    bVar = bVar6;
                }
                bVar.B(true, g30.a.REWARDS_CARD);
                return;
            }
            b bVar7 = this.onPaymentCheckoutNavigationListener;
            if (bVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                bVar7 = null;
            }
            bVar7.B(false, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d4(DisplayCard displayCard, k kVar) {
        np.l lVar;
        LinearLayout linearLayout;
        v30.c cVar = null;
        if (displayCard.getIsCardOnFile()) {
            v30.c cVar2 = kVar.viewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar2 = null;
            }
            String strO = displayCard.getDetails().o();
            Intrinsics.checkNotNullExpressionValue(strO, "getCardToken(...)");
            cVar2.f1(strO);
        }
        if (displayCard.getIssuer() != g30.b.GC) {
            v30.c cVar3 = kVar.viewModel;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar3 = null;
            }
            String strO2 = displayCard.getDetails().o();
            Intrinsics.checkNotNullExpressionValue(strO2, "getCardToken(...)");
            cVar3.m1(strO2);
        } else {
            v30.c cVar4 = kVar.viewModel;
            if (cVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar4 = null;
            }
            String strO3 = displayCard.getDetails().o();
            Intrinsics.checkNotNullExpressionValue(strO3, "getCardToken(...)");
            cVar4.k1(strO3);
        }
        v30.c cVar5 = kVar.viewModel;
        if (cVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            cVar = cVar5;
        }
        List list = (List) cVar.j0().getValue();
        if (list != null && list.isEmpty() && (lVar = kVar.get_binding()) != null && (linearLayout = lVar.svCardImageLayout) != null) {
            linearLayout.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    private final void e3() {
        LinearLayout linearLayout;
        np.l lVar = get_binding();
        if (lVar == null || (linearLayout = lVar.storedValueCardContainer) == null) {
            return;
        }
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = linearLayout.getChildAt(i2);
            StoredValueSummaryView storedValueSummaryView = childAt instanceof StoredValueSummaryView ? (StoredValueSummaryView) childAt : null;
            if (storedValueSummaryView != null) {
                StoredValueSummaryView.s(storedValueSummaryView, null, 1, null);
            }
        }
    }

    private final void e4(final String token) {
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            t30.p pVar = this.deleteWarning;
            if (pVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deleteWarning");
                pVar = null;
            }
            pVar.p(f0.d(activity, "payment_delete_sv_alert_title"));
            pVar.n(f0.d(activity, "payment_delete_sv_alert_message"));
            pVar.l(new Function0() { // from class: p30.a7
                public final Object invoke() {
                    return com.disney.wdpro.paymentsui.fragments.k.f4(this.a, token);
                }
            });
            t30.p.f(pVar, false, 1, null);
            pVar.q();
        }
    }

    private final void f3(boolean shouldEnable) {
        l4(shouldEnable);
        o4(shouldEnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f4(k kVar, String str) {
        Button button;
        LinearLayout linearLayout;
        b bVar = kVar.onPaymentCheckoutNavigationListener;
        v30.c cVar = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            bVar = null;
        }
        bVar.o(n30.c.UseDifferentPaymentMethod);
        v30.c cVar2 = kVar.viewModel;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            cVar = cVar2;
        }
        cVar.k1(str);
        np.l lVar = kVar.get_binding();
        if (lVar != null && (linearLayout = lVar.svCardImageLayout) != null) {
            linearLayout.setVisibility(0);
        }
        np.l lVar2 = kVar.get_binding();
        if (lVar2 != null && (button = lVar2.addStoredValueCardButton) != null) {
            button.setVisibility(0);
        }
        kVar.wasPriceUpdated = true;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g3, reason: from getter */
    public final np.l get_binding() {
        return this._binding;
    }

    private final void g4(boolean isChecked) {
        com.disney.wdpro.payments.models.c details;
        com.disney.wdpro.payments.models.c details2;
        v30.c cVar = this.viewModel;
        b bVar = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        DisplayCard displayCard = (DisplayCard) cVar.k0().getValue();
        if (displayCard != null && (details2 = displayCard.getDetails()) != null) {
            details2.j(isChecked);
        }
        if (isChecked) {
            v30.c cVar2 = this.viewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar2 = null;
            }
            DisplayCard displayCard2 = (DisplayCard) cVar2.k0().getValue();
            if (displayCard2 != null) {
                t30.d.c(displayCard2);
            }
            b bVar2 = this.onPaymentCheckoutNavigationListener;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            } else {
                bVar = bVar2;
            }
            bVar.a(n30.c.SaveDvicToProfileCheck, MapsKt.emptyMap());
            return;
        }
        v30.c cVar3 = this.viewModel;
        if (cVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar3 = null;
        }
        DisplayCard displayCard3 = (DisplayCard) cVar3.k0().getValue();
        if (displayCard3 != null && (details = displayCard3.getDetails()) != null) {
            details.b0(CollectionsKt.emptyList());
        }
        b bVar3 = this.onPaymentCheckoutNavigationListener;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
        } else {
            bVar = bVar3;
        }
        bVar.a(n30.c.SaveDvicToProfileUncheck, MapsKt.emptyMap());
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
    private final void h4() {
        LinearLayout linearLayout;
        DisplayCard card;
        v30.c cVar;
        v30.c cVar2;
        v30.c cVar3;
        v30.c cVar4;
        LinearLayout linearLayout2;
        DisplayCard card2;
        np.l lVar = get_binding();
        if (lVar != null && (linearLayout2 = lVar.storedValueCardContainer) != null) {
            int childCount = linearLayout2.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = linearLayout2.getChildAt(i2);
                StoredValueSummaryView storedValueSummaryView = childAt instanceof StoredValueSummaryView ? (StoredValueSummaryView) childAt : null;
                if (storedValueSummaryView != null && (card2 = storedValueSummaryView.getCard()) != null && (t30.k.b(Double.valueOf(card2.getBalance())) || card2.getDetails().k().booleanValue())) {
                    t30.j.a(storedValueSummaryView);
                    j4();
                }
            }
        }
        v30.c cVar5 = this.viewModel;
        if (cVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar5 = null;
        }
        if (!t30.k.b((Double) cVar5.h1().getValue())) {
            v30.c cVar6 = this.viewModel;
            if (cVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar6 = null;
            }
            double orderAmount = cVar6.getOrderAmount();
            v30.c cVar7 = this.viewModel;
            if (cVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar7 = null;
            }
            Double dH0 = cVar7.H0();
            if (!t30.k.b(Double.valueOf(t30.k.c(orderAmount - (dH0 != null ? dH0.doubleValue() : 0.0d), 2)))) {
                v30.c cVar8 = this.viewModel;
                if (cVar8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    cVar8 = null;
                }
                if (!v30.e.e(cVar8)) {
                    return;
                }
            }
        }
        np.l lVar2 = get_binding();
        if (lVar2 == null || (linearLayout = lVar2.storedValueCardContainer) == null) {
            return;
        }
        int childCount2 = linearLayout.getChildCount();
        for (int i3 = 0; i3 < childCount2; i3++) {
            View childAt2 = linearLayout.getChildAt(i3);
            StoredValueSummaryView storedValueSummaryView2 = childAt2 instanceof StoredValueSummaryView ? (StoredValueSummaryView) childAt2 : null;
            if (storedValueSummaryView2 != null && (card = storedValueSummaryView2.getCard()) != null) {
                if (t30.k.b(Double.valueOf(card.getAppliedAmount()))) {
                    v30.c cVar9 = this.viewModel;
                    if (cVar9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        cVar9 = null;
                    }
                    t30.j.b(cVar9, storedValueSummaryView2, card);
                } else if ((card.getWasRemoved() || t30.k.b(Double.valueOf(card.getAppliedAmount()))) && card.getIssuer() == g30.b.GC) {
                    v30.c cVar10 = this.viewModel;
                    if (cVar10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        cVar10 = null;
                    }
                    if (!v30.e.a(cVar10)) {
                        v30.c cVar11 = this.viewModel;
                        if (cVar11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar11 = null;
                        }
                        t30.j.b(cVar11, storedValueSummaryView2, card);
                    } else if ((!card.getWasRemoved() || t30.k.b(Double.valueOf(card.getAppliedAmount()))) && card.getIssuer() == g30.b.SV) {
                        cVar = this.viewModel;
                        if (cVar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar = null;
                        }
                        if (!v30.e.b(cVar)) {
                            cVar2 = this.viewModel;
                            if (cVar2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                cVar2 = null;
                            }
                            t30.j.b(cVar2, storedValueSummaryView2, card);
                        } else if (card.getWasRemoved() || t30.k.b(Double.valueOf(card.getAppliedAmount()))) {
                            cVar3 = this.viewModel;
                            if (cVar3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                cVar3 = null;
                            }
                            if (!v30.e.d(cVar3)) {
                                cVar4 = this.viewModel;
                                if (cVar4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    cVar4 = null;
                                }
                                t30.j.b(cVar4, storedValueSummaryView2, card);
                            }
                        }
                    } else if (card.getWasRemoved()) {
                        cVar3 = this.viewModel;
                        if (cVar3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar3 = null;
                        }
                        if (!v30.e.d(cVar3)) {
                            cVar4 = this.viewModel;
                            if (cVar4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                cVar4 = null;
                            }
                            t30.j.b(cVar4, storedValueSummaryView2, card);
                        }
                    } else {
                        cVar3 = this.viewModel;
                        if (cVar3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar3 = null;
                        }
                        if (!v30.e.d(cVar3)) {
                            cVar4 = this.viewModel;
                            if (cVar4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                cVar4 = null;
                            }
                            t30.j.b(cVar4, storedValueSummaryView2, card);
                        }
                    }
                } else if (card.getWasRemoved()) {
                    cVar = this.viewModel;
                    if (cVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        cVar = null;
                    }
                    if (!v30.e.b(cVar)) {
                        cVar2 = this.viewModel;
                        if (cVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar2 = null;
                        }
                        t30.j.b(cVar2, storedValueSummaryView2, card);
                    } else if (card.getWasRemoved()) {
                        cVar3 = this.viewModel;
                        if (cVar3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar3 = null;
                        }
                        if (!v30.e.d(cVar3)) {
                            cVar4 = this.viewModel;
                            if (cVar4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                cVar4 = null;
                            }
                            t30.j.b(cVar4, storedValueSummaryView2, card);
                        }
                    } else {
                        cVar3 = this.viewModel;
                        if (cVar3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar3 = null;
                        }
                        if (!v30.e.d(cVar3)) {
                            cVar4 = this.viewModel;
                            if (cVar4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                cVar4 = null;
                            }
                            t30.j.b(cVar4, storedValueSummaryView2, card);
                        }
                    }
                } else {
                    cVar = this.viewModel;
                    if (cVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        cVar = null;
                    }
                    if (!v30.e.b(cVar)) {
                        cVar2 = this.viewModel;
                        if (cVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar2 = null;
                        }
                        t30.j.b(cVar2, storedValueSummaryView2, card);
                    } else if (card.getWasRemoved()) {
                        cVar3 = this.viewModel;
                        if (cVar3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar3 = null;
                        }
                        if (!v30.e.d(cVar3)) {
                            cVar4 = this.viewModel;
                            if (cVar4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                cVar4 = null;
                            }
                            t30.j.b(cVar4, storedValueSummaryView2, card);
                        }
                    } else {
                        cVar3 = this.viewModel;
                        if (cVar3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar3 = null;
                        }
                        if (!v30.e.d(cVar3)) {
                            cVar4 = this.viewModel;
                            if (cVar4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                cVar4 = null;
                            }
                            t30.j.b(cVar4, storedValueSummaryView2, card);
                        }
                    }
                }
            }
        }
    }

    private final void i3(double price) {
        this.wasPriceUpdated = true;
        t30.e.INSTANCE.i0(t30.k.c(price, 2));
        v30.c cVar = this.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        cVar.y1(price);
        s4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean i4() {
        FrameLayout frameLayout;
        v30.c cVar = this.viewModel;
        v30.c cVar2 = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        if (cVar.getIsOrderCompleted()) {
            return false;
        }
        v30.c cVar3 = this.viewModel;
        if (cVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar3 = null;
        }
        if (!cVar3.getShowWallet()) {
            v30.c cVar4 = this.viewModel;
            if (cVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                cVar2 = cVar4;
            }
            List list = (List) cVar2.h0().getValue();
            if (list == null || !list.isEmpty()) {
                return false;
            }
        }
        if (this.dvicRadioSelected) {
            return false;
        }
        np.l lVar = get_binding();
        return lVar == null || (frameLayout = lVar.walletConsentContainer) == null || frameLayout.getVisibility() != 0;
    }

    private final void j3() {
        Button button;
        FrameLayout frameLayout;
        TextView textView;
        this.shouldLoadDvic = false;
        np.l lVar = get_binding();
        if (lVar != null && (textView = lVar.walletReloadConfirmLabel) != null) {
            t30.e.INSTANCE.p();
            textView.setText(f0.f(this, "payment_reload_wallet_card_label"));
        }
        np.l lVar2 = get_binding();
        if (lVar2 != null && (frameLayout = lVar2.walletConsentContainer) != null) {
            frameLayout.setVisibility(0);
        }
        np.l lVar3 = get_binding();
        if (lVar3 != null && (button = lVar3.addCreditCardToWalletButton) != null) {
            button.setVisibility(8);
        }
        this.walletConsentFragment = t.INSTANCE.a(this.displayStyle, this.analyticsService);
        int iX0 = getChildFragmentManager().x0();
        for (int i2 = 0; i2 < iX0; i2++) {
            getChildFragmentManager().h1();
        }
        t tVar = this.walletConsentFragment;
        if (tVar != null) {
            m0 m0VarR = getChildFragmentManager().r();
            m0VarR.w(pm.f.walletConsentContainer, tVar, t.class.getSimpleName());
            m0VarR.k();
        }
    }

    private final void j4() {
        TextView textView;
        np.l lVar = get_binding();
        if (lVar == null || (textView = lVar.unsupportedSvCardMessage) == null) {
            return;
        }
        textView.setText(f0.f(this, "payment_sv_unsupported_banner_error"));
        textView.setVisibility(0);
    }

    private final void k3(com.disney.wdpro.payments.models.n session) {
        Button button;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        ImageView imageView;
        ImageView imageView2;
        Loader loader;
        TextView textView;
        TextView textView2;
        com.disney.wdpro.payments.models.h hVarD;
        LinkedHashMap<String, Integer> linkedHashMapI;
        Integer num;
        this.session = session;
        v30.c cVar = this.viewModel;
        Map<String, String> map = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        v30.c.Companion companionB0 = cVar.b0();
        if (session != null && (hVarD = session.d()) != null && (linkedHashMapI = hVarD.i()) != null && (num = linkedHashMapI.get("CREDIT_CARD")) != null) {
            int iIntValue = num.intValue();
            Map<String, String> map2 = this.analyticsContextMap;
            b bVar = this.onPaymentCheckoutNavigationListener;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                bVar = null;
            }
            g0.N(map2, iIntValue, bVar);
        }
        t30.e eVar = t30.e.INSTANCE;
        eVar.p();
        np.l lVar = get_binding();
        if (lVar != null && (textView2 = lVar.walletErrorMessage) != null) {
            eVar.p();
            textView2.setText((CharSequence) null);
        }
        if (companionB0.b() >= 1 || companionB0.c() >= 1) {
            try {
                this.images = eVar.m("m");
                np.l lVar2 = get_binding();
                if (lVar2 != null && (imageView2 = lVar2.disneyGiftCardIcon) != null) {
                    c0 c0Var = new c0(imageView2);
                    String[] strArr = new String[1];
                    Map<String, String> map3 = this.images;
                    if (map3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("images");
                        map3 = null;
                    }
                    strArr[0] = map3.get("GIFT_CARD");
                    AsyncTaskInstrumentation.execute(c0Var, strArr);
                }
                np.l lVar3 = get_binding();
                if (lVar3 != null && (imageView = lVar3.disneyRewardsCardIcon) != null) {
                    c0 c0Var2 = new c0(imageView);
                    String[] strArr2 = new String[1];
                    Map<String, String> map4 = this.images;
                    if (map4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("images");
                    } else {
                        map = map4;
                    }
                    strArr2[0] = map.get("REWARDS_CARD");
                    AsyncTaskInstrumentation.execute(c0Var2, strArr2);
                }
            } catch (NullPointerException e2) {
                ((com.disney.wdpro.commons.f) this).crashHelper.recordHandledException(e2);
            }
            np.l lVar4 = get_binding();
            if (lVar4 != null && (linearLayout2 = lVar4.storedValueLayout) != null) {
                linearLayout2.setVisibility(0);
            }
            np.l lVar5 = get_binding();
            if (lVar5 != null && (linearLayout = lVar5.storedValueCardContainer) != null) {
                linearLayout.setVisibility(0);
            }
            np.l lVar6 = get_binding();
            if (lVar6 != null && (button = lVar6.addStoredValueCardButton) != null) {
                button.setVisibility(0);
            }
        }
        np.l lVar7 = get_binding();
        if (lVar7 != null && (textView = lVar7.creditCardSummaryDescription) != null) {
            textView.setVisibility(0);
        }
        np.l lVar8 = get_binding();
        if (lVar8 == null || (loader = lVar8.loadingCardSpinner) == null) {
            return;
        }
        loader.setVisibility(8);
    }

    private final void k4(v30.c.Companion cardCount, List<DisplayCard> cards) {
        Button button;
        Button button2;
        Button button3;
        Button button4;
        if (cards != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : cards) {
                if (!t30.k.b(Double.valueOf(((DisplayCard) obj).getAppliedAmount()))) {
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
            if (cardCount.d() == 1 && size == 0 && !cards.isEmpty()) {
                np.l lVar = get_binding();
                if (lVar != null && (button4 = lVar.addStoredValueCardButton) != null) {
                    button4.setVisibility(8);
                }
            } else {
                v30.c cVar = this.viewModel;
                if (cVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    cVar = null;
                }
                if (t30.j.e(cVar, arrayList, cardCount)) {
                    np.l lVar2 = get_binding();
                    if (lVar2 != null && (button3 = lVar2.addStoredValueCardButton) != null) {
                        button3.setVisibility(0);
                    }
                } else {
                    np.l lVar3 = get_binding();
                    if (lVar3 != null && (button2 = lVar3.addStoredValueCardButton) != null) {
                        button2.setVisibility(8);
                    }
                }
            }
        } else {
            np.l lVar4 = get_binding();
            if (lVar4 != null && (button = lVar4.addStoredValueCardButton) != null) {
                button.setVisibility(0);
            }
        }
        d3();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    private final void l3(List<DisplayCard> cards) throws ParseException {
        Button button;
        final CreditCardSummaryView creditCardSummaryView;
        boolean cvvRequired;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        try {
            np.l lVar = get_binding();
            if (lVar != null && (linearLayout2 = lVar.creditCardContainer) != null) {
                linearLayout2.removeAllViews();
            }
        } catch (Exception unused) {
        }
        List<DisplayCard> list = cards;
        v30.c cVar = null;
        if (list == null || list.isEmpty()) {
            Y3(false);
        } else {
            DisplayCard displayCard = (DisplayCard) CollectionsKt.firstOrNull(cards);
            if (displayCard != null) {
                t30.e eVar = t30.e.INSTANCE;
                if (eVar.x().q()) {
                    com.disney.wdpro.payments.models.l lVarU = displayCard.getDetails().u();
                    String strB = lVarU != null ? lVarU.b() : null;
                    if (strB == null || strB.length() == 0) {
                        Context contextRequireContext = requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        v30.c cVar2 = this.viewModel;
                        if (cVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar2 = null;
                        }
                        creditCardSummaryView = new CreditCardSummaryView(contextRequireContext, null, cVar2.f0());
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
                final Function1 function1 = new Function1() { // from class: p30.q6
                    public final Object invoke(Object obj) {
                        return com.disney.wdpro.paymentsui.fragments.k.m3(creditCardSummaryView, (View) obj);
                    }
                };
                creditCardSummaryView.setCvvClickListener(new View.OnClickListener() { // from class: p30.s6
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        com.disney.wdpro.paymentsui.fragments.k.n3(function1, view);
                    }
                });
                creditCardSummaryView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                if (displayCard.getIsCardOnFile()) {
                    cvvRequired = eVar.x().v();
                } else {
                    v30.c cVar3 = this.viewModel;
                    if (cVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        cVar3 = null;
                    }
                    cvvRequired = cVar3.getCvvRequired();
                }
                creditCardSummaryView.v(displayCard, cvvRequired);
                creditCardSummaryView.setSummaryViewListener(this.creditSummaryViewListener);
                v30.c cVar4 = this.viewModel;
                if (cVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    cVar4 = null;
                }
                creditCardSummaryView.o(cVar4.getIsOrderCompleted());
                this.stagedCardView = creditCardSummaryView;
                np.l lVar2 = get_binding();
                if (lVar2 != null && (linearLayout = lVar2.creditCardContainer) != null) {
                    linearLayout.addView(creditCardSummaryView);
                }
            }
            np.l lVar3 = get_binding();
            if (lVar3 != null && (button = lVar3.addCreditCardToWalletButton) != null) {
                button.setVisibility(8);
            }
        }
        v30.c cVar5 = this.viewModel;
        if (cVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            cVar = cVar5;
        }
        cVar.X0();
    }

    private final void l4(boolean shouldEnable) {
        FrameLayout frameLayout;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        np.l lVar = get_binding();
        if (lVar != null && (linearLayout2 = lVar.dvicCardOuterLayout) != null) {
            t30.u.e(linearLayout2, shouldEnable, false, 2, null);
        }
        np.l lVar2 = get_binding();
        if (lVar2 != null && (linearLayout = lVar2.creditCardOuterLayout) != null) {
            t30.u.e(linearLayout, shouldEnable, false, 2, null);
        }
        np.l lVar3 = get_binding();
        if (lVar3 == null || (frameLayout = lVar3.walletConsentContainer) == null) {
            return;
        }
        frameLayout.setVisibility((shouldEnable && t30.e.INSTANCE.G()) ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m3(CreditCardSummaryView creditCardSummaryView, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        creditCardSummaryView.q();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004c  */
    private final void m4(boolean reloadCards) {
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
        v30.c cVar = this.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        DisplayCard displayCard4 = (DisplayCard) cVar.k0().getValue();
        if (displayCard4 == null) {
            boolValueOf = null;
        } else {
            v30.c cVar2 = this.viewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar2 = null;
            }
            List list = (List) cVar2.h0().getValue();
            if (list == null || (displayCard3 = (DisplayCard) CollectionsKt.firstOrNull(list)) == null) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(Intrinsics.areEqual(displayCard4.getDetails().o(), displayCard3.getDetails().o()));
            }
        }
        np.l lVar = get_binding();
        if (lVar != null && (textView = lVar.creditDvicMatchWarning) != null) {
            textView.setText(Html.fromHtml(f0.f(this, "payment_dvic_wallet_match_warning_text"), 0));
            textView.setVisibility((this.dvicRadioSelected || Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) ? 0 : 8);
        }
        v30.c cVar3 = this.viewModel;
        if (cVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar3 = null;
        }
        if (t30.d.d(cVar3)) {
            np.l lVar2 = get_binding();
            if (lVar2 != null && (linearLayout3 = lVar2.saveToProfileLayout) != null) {
                t30.u.e(linearLayout3, false, false, 2, null);
            }
            np.l lVar3 = get_binding();
            if (lVar3 != null && (dpayHyperionCheckBox = lVar3.dvicSaveToProfile) != null) {
                dpayHyperionCheckBox.c(Boolean.FALSE);
            }
        }
        if (this.dvicRadioSelected) {
            Y3(false);
            np.l lVar4 = get_binding();
            if (lVar4 != null && (linearLayout2 = lVar4.displayCreditCardLayout) != null) {
                linearLayout2.setVisibility(8);
            }
        } else {
            v30.c cVar4 = this.viewModel;
            if (cVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar4 = null;
            }
            Y3(cVar4.getShowWallet());
        }
        np.l lVar5 = get_binding();
        if (lVar5 != null && (linearLayout = lVar5.dvicDisplayLayout) != null) {
            linearLayout.setVisibility(this.dvicRadioSelected ? 0 : 8);
        }
        np.l lVar6 = get_binding();
        if (lVar6 != null && (radioButton2 = lVar6.creditRadioButton) != null) {
            radioButton2.setChecked(!this.dvicRadioSelected);
        }
        np.l lVar7 = get_binding();
        if (lVar7 != null && (radioButton = lVar7.dvicRadioButton) != null) {
            radioButton.setChecked(this.dvicRadioSelected);
        }
        if (reloadCards) {
            if (this.dvicRadioSelected) {
                v30.c cVar5 = this.viewModel;
                if (cVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    cVar5 = null;
                }
                List list2 = (List) cVar5.h0().getValue();
                if (list2 != null && (displayCard2 = (DisplayCard) CollectionsKt.firstOrNull(list2)) != null) {
                    v30.c cVar6 = this.viewModel;
                    if (cVar6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        cVar6 = null;
                    }
                    cVar6.K0(displayCard2);
                }
                v30.c cVar7 = this.viewModel;
                if (cVar7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    cVar7 = null;
                }
                DisplayCard displayCard5 = (DisplayCard) cVar7.k0().getValue();
                if (displayCard5 != null) {
                    v30.c cVar8 = this.viewModel;
                    if (cVar8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        cVar8 = null;
                    }
                    v30.c.B1(cVar8, displayCard5, false, 2, null);
                    return;
                }
                return;
            }
            v30.c cVar9 = this.viewModel;
            if (cVar9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar9 = null;
            }
            DisplayCard displayCard6 = (DisplayCard) cVar9.k0().getValue();
            if (displayCard6 != null) {
                v30.c cVar10 = this.viewModel;
                if (cVar10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    cVar10 = null;
                }
                cVar10.K0(displayCard6);
            }
            v30.c cVar11 = this.viewModel;
            if (cVar11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar11 = null;
            }
            List list3 = (List) cVar11.h0().getValue();
            if (list3 == null || (displayCard = (DisplayCard) CollectionsKt.firstOrNull(list3)) == null) {
                return;
            }
            v30.c cVar12 = this.viewModel;
            if (cVar12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar12 = null;
            }
            v30.c.B1(cVar12, displayCard, false, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n3(Function1 function1, View view) {
        function1.invoke(view);
    }

    static /* synthetic */ void n4(k kVar, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        kVar.m4(z);
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0184  */
    private final void o3(DisplayCard card, boolean loadDvic) throws ParseException {
        np.l lVar;
        ImageView imageView;
        np.l lVar2;
        FrameLayout frameLayout;
        ImageView imageView2;
        List mutableList;
        DpayHyperionCheckBox dpayHyperionCheckBox;
        final RadioButton radioButton;
        LinearLayout linearLayout;
        final RadioButton radioButton2;
        LinearLayout linearLayout2;
        RadioButton radioButton3;
        TextView textView;
        LinearLayout linearLayout3;
        LinearLayout linearLayout4;
        LinearLayout linearLayout5;
        this.shouldLoadDvic = true;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Unit unit = null;
        CreditCardSummaryView creditCardSummaryView = new CreditCardSummaryView(contextRequireContext, null);
        creditCardSummaryView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        creditCardSummaryView.x(card);
        creditCardSummaryView.setSummaryViewListener(this.creditSummaryViewListener);
        np.l lVar3 = get_binding();
        if (lVar3 != null && (linearLayout5 = lVar3.dvicCardContainer) != null) {
            linearLayout5.removeAllViews();
        }
        np.l lVar4 = get_binding();
        if (lVar4 != null && (linearLayout4 = lVar4.dvicCardContainer) != null) {
            linearLayout4.addView(creditCardSummaryView);
        }
        np.l lVar5 = get_binding();
        boolean z = false;
        if (lVar5 != null && (linearLayout3 = lVar5.dvicGraySpace) != null) {
            linearLayout3.setVisibility(0);
        }
        np.l lVar6 = get_binding();
        int i2 = 8;
        if (lVar6 != null && (textView = lVar6.creditCardSummaryDescription) != null) {
            textView.setVisibility(8);
        }
        np.l lVar7 = get_binding();
        if (lVar7 != null && (radioButton3 = lVar7.dvicRadioButton) != null) {
            radioButton3.setText(f0.k(this, "payment_save_dvic_header", new Object[0]));
            radioButton3.setVisibility(0);
        }
        np.l lVar8 = get_binding();
        if (lVar8 != null && (linearLayout2 = lVar8.dvicCardOuterLayout) != null) {
            linearLayout2.setVisibility(0);
            linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: p30.l6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.k.q3(this.a, view);
                }
            });
        }
        np.l lVar9 = get_binding();
        if (lVar9 != null && (radioButton2 = lVar9.creditRadioButton) != null) {
            radioButton2.setVisibility(0);
            radioButton2.setOnClickListener(new View.OnClickListener() { // from class: p30.m6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.k.r3(radioButton2, this, view);
                }
            });
        }
        np.l lVar10 = get_binding();
        if (lVar10 != null && (linearLayout = lVar10.creditCardOuterLayout) != null) {
            linearLayout.setVisibility(0);
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: p30.n6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.k.s3(this.a, view);
                }
            });
        }
        np.l lVar11 = get_binding();
        if (lVar11 != null && (radioButton = lVar11.dvicRadioButton) != null) {
            radioButton.setVisibility(0);
            radioButton.setOnClickListener(new View.OnClickListener() { // from class: p30.o6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.k.t3(radioButton, this, view);
                }
            });
        }
        t30.e eVar = t30.e.INSTANCE;
        if (eVar.x().u()) {
            np.l lVar12 = get_binding();
            if (lVar12 != null && (dpayHyperionCheckBox = lVar12.dvicSaveToProfile) != null) {
                dpayHyperionCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: p30.p6
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        com.disney.wdpro.paymentsui.fragments.k.u3(this.a, compoundButton, z2);
                    }
                });
            }
            v30.c cVar = this.viewModel;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar = null;
            }
            List list = (List) cVar.I0().getValue();
            if (list != null && (mutableList = CollectionsKt.toMutableList(list)) != null) {
                String strO = card.getDetails().o();
                Intrinsics.checkNotNullExpressionValue(strO, "getCardToken(...)");
                boolean zT = t30.d.t(mutableList, strO);
                np.l lVar13 = get_binding();
                if (lVar13 != null) {
                    LinearLayout linearLayout6 = lVar13.saveToProfileLayout;
                    if (!zT) {
                        v30.c cVar2 = this.viewModel;
                        if (cVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar2 = null;
                        }
                        if (t30.d.d(cVar2)) {
                            TextView textView2 = lVar13.walletLimitPrompt;
                            eVar.p();
                            textView2.setText((CharSequence) null);
                            textView2.setVisibility(0);
                            lVar13.dvicSaveCardToProfileHint.setVisibility(8);
                            lVar13.dvicSaveCardToProfileDisclaimer.setVisibility(8);
                        } else {
                            lVar13.walletLimitPrompt.setVisibility(8);
                            lVar13.dvicSaveCardToProfileHint.setVisibility(0);
                            lVar13.dvicSaveCardToProfileDisclaimer.setVisibility(0);
                            a4();
                        }
                        i2 = 0;
                    }
                    linearLayout6.setVisibility(i2);
                }
            }
        }
        String cardArtName = card.getCardArtName();
        if (cardArtName == null) {
            lVar = get_binding();
            if (lVar != null && (imageView = lVar.dvicIconView) != null) {
                d0.a(imageView, eVar.m("m").get("dvis"));
                Unit unit2 = Unit.INSTANCE;
            }
        } else {
            np.l lVar14 = get_binding();
            if (lVar14 != null && (imageView2 = lVar14.dvicIconView) != null) {
                String strK = t30.d.k(cardArtName);
                if (strK == null) {
                    strK = eVar.m("m").get("dvis");
                }
                d0.a(imageView2, strK);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                lVar = get_binding();
                if (lVar != null) {
                    d0.a(imageView, eVar.m("m").get("dvis"));
                    Unit unit3 = Unit.INSTANCE;
                }
            }
        }
        eVar.p();
        eVar.p();
        if ((eVar.L() || eVar.M() || loadDvic) && ((lVar2 = get_binding()) == null || (frameLayout = lVar2.walletConsentContainer) == null || frameLayout.getVisibility() != 0 || eVar.R())) {
            z = true;
        }
        this.dvicRadioSelected = z;
        m4(true);
    }

    private final void o4(boolean shouldEnable) {
        LinearLayout linearLayout;
        np.l lVar = get_binding();
        if (lVar == null || (linearLayout = lVar.storedValueLayout) == null) {
            return;
        }
        t30.u.e(linearLayout, shouldEnable, false, 2, null);
    }

    static /* synthetic */ void p3(k kVar, DisplayCard displayCard, boolean z, int i2, Object obj) throws ParseException {
        if ((i2 & 2) != 0) {
            z = true;
        }
        kVar.o3(displayCard, z);
    }

    private final void p4() {
        t30.e eVar = t30.e.INSTANCE;
        if (!eVar.o().d()) {
            np.l lVar = get_binding();
            if (lVar != null) {
                ImageView imageView = lVar.disVisaCardIconView;
                Intrinsics.checkNotNullExpressionValue(imageView, "disVisaCardIconView");
                d0.a(imageView, eVar.m("m").get("dvis"));
                ImageView imageView2 = lVar.visaCardIconView;
                Intrinsics.checkNotNullExpressionValue(imageView2, "visaCardIconView");
                d0.a(imageView2, eVar.m("m").get("vis"));
                ImageView imageView3 = lVar.amxCardIconView;
                Intrinsics.checkNotNullExpressionValue(imageView3, "amxCardIconView");
                d0.a(imageView3, eVar.m("m").get("amx"));
                ImageView imageView4 = lVar.masCardIconView;
                Intrinsics.checkNotNullExpressionValue(imageView4, "masCardIconView");
                d0.a(imageView4, eVar.m("m").get("mas"));
                ImageView imageView5 = lVar.discoverCardIconView;
                Intrinsics.checkNotNullExpressionValue(imageView5, "discoverCardIconView");
                d0.a(imageView5, eVar.m("m").get("dnn"));
                ImageView imageView6 = lVar.dinersCardIconView;
                Intrinsics.checkNotNullExpressionValue(imageView6, "dinersCardIconView");
                d0.a(imageView6, eVar.m("m").get("din"));
                ImageView imageView7 = lVar.jpCtyBnkCardIconView;
                Intrinsics.checkNotNullExpressionValue(imageView7, "jpCtyBnkCardIconView");
                d0.a(imageView7, eVar.m("m").get("jcb"));
                ImageView imageView8 = lVar.chnaUnPyCardIconView;
                Intrinsics.checkNotNullExpressionValue(imageView8, "chnaUnPyCardIconView");
                d0.a(imageView8, eVar.m("m").get("cup"));
                return;
            }
            return;
        }
        np.l lVar2 = get_binding();
        LinearLayout linearLayout = lVar2 != null ? lVar2.issuerIconLayout : null;
        int childCount = linearLayout != null ? linearLayout.getChildCount() : 0;
        List<String> listA = eVar.o().a();
        if (childCount < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            if (i2 < listA.size()) {
                View childAt = linearLayout != null ? linearLayout.getChildAt(i2) : null;
                ImageView imageView9 = childAt instanceof ImageView ? (ImageView) childAt : null;
                if (imageView9 != null) {
                    d0.a(imageView9, t30.e.INSTANCE.m("m").get(listA.get(i2)));
                }
            } else {
                View childAt2 = linearLayout != null ? linearLayout.getChildAt(i2) : null;
                ImageView imageView10 = childAt2 instanceof ImageView ? (ImageView) childAt2 : null;
                if (imageView10 != null) {
                    d0.a(imageView10, t30.e.INSTANCE.m("m").get(listA.get(0)));
                }
                View childAt3 = linearLayout != null ? linearLayout.getChildAt(i2) : null;
                ImageView imageView11 = childAt3 instanceof ImageView ? (ImageView) childAt3 : null;
                if (imageView11 != null) {
                    imageView11.setVisibility(4);
                }
            }
            if (i2 == childCount) {
                return;
            } else {
                i2++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q3(k kVar, View view) {
        RadioButton radioButton;
        np.l lVar = kVar.get_binding();
        if (lVar == null || (radioButton = lVar.dvicRadioButton) == null || !radioButton.isSelected()) {
            t30.e.INSTANCE.Y();
            b bVar = kVar.onPaymentCheckoutNavigationListener;
            v30.c cVar = null;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                bVar = null;
            }
            bVar.a(n30.c.DvicSelected, MapsKt.emptyMap());
            kVar.dvicRadioSelected = true;
            v30.c cVar2 = kVar.viewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                cVar = cVar2;
            }
            cVar.t1(false);
            kVar.m4(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r3(RadioButton radioButton, k kVar, View view) {
        if (radioButton.isSelected()) {
            return;
        }
        t30.e.INSTANCE.Y();
        b bVar = kVar.onPaymentCheckoutNavigationListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            bVar = null;
        }
        bVar.a(n30.c.CreditCardSelected, MapsKt.emptyMap());
        kVar.dvicRadioSelected = false;
        kVar.m4(true);
    }

    public static /* synthetic */ void r4(k kVar, DisplayCard displayCard, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        kVar.q4(displayCard, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s3(k kVar, View view) {
        RadioButton radioButton;
        np.l lVar = kVar.get_binding();
        if (lVar == null || (radioButton = lVar.creditRadioButton) == null || !radioButton.isSelected()) {
            t30.e.INSTANCE.Y();
            b bVar = kVar.onPaymentCheckoutNavigationListener;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                bVar = null;
            }
            bVar.a(n30.c.CreditCardSelected, MapsKt.emptyMap());
            kVar.dvicRadioSelected = false;
            kVar.m4(true);
        }
    }

    private final void s4() {
        LinearLayout linearLayout;
        np.l lVar = get_binding();
        if (lVar == null || (linearLayout = lVar.storedValueCardContainer) == null) {
            return;
        }
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = linearLayout.getChildAt(i2);
            StoredValueSummaryView storedValueSummaryView = childAt instanceof StoredValueSummaryView ? (StoredValueSummaryView) childAt : null;
            if (storedValueSummaryView != null) {
                storedValueSummaryView.Q();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t3(RadioButton radioButton, k kVar, View view) {
        if (radioButton.isSelected()) {
            return;
        }
        t30.e.INSTANCE.Y();
        b bVar = kVar.onPaymentCheckoutNavigationListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            bVar = null;
        }
        bVar.a(n30.c.DvicSelected, MapsKt.emptyMap());
        kVar.dvicRadioSelected = true;
        kVar.m4(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u3(k kVar, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "v");
        kVar.g4(compoundButton.isEnabled() && z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void v3(List<DisplayCard> cards, boolean shouldRerunPrice) throws NoWhenBranchMatchedException, IOException {
        Button button;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        LinearLayout linearLayout3;
        LinearLayout linearLayout4;
        try {
            np.l lVar = get_binding();
            if (lVar != null && (linearLayout4 = lVar.storedValueCardContainer) != null) {
                linearLayout4.removeAllViews();
            }
        } catch (Exception unused) {
        }
        v30.c cVar = this.viewModel;
        v30.c cVar2 = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        v30.c.Companion companionB0 = cVar.b0();
        List<DisplayCard> list = cards;
        if (list == null || list.isEmpty()) {
            np.l lVar2 = get_binding();
            if (lVar2 != null && (button = lVar2.addStoredValueCardButton) != null) {
                button.setVisibility(0);
            }
        } else {
            for (final DisplayCard displayCard : CollectionsKt.sortedWith(cards, new t30.i(false))) {
                g30.b issuer = displayCard.getIssuer();
                g30.b bVar = g30.b.GC;
                if (issuer == bVar) {
                    boolean zW = t30.e.INSTANCE.x().w();
                    Context contextRequireContext = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    final StoredValueSummaryView storedValueSummaryView = new StoredValueSummaryView(contextRequireContext, null);
                    storedValueSummaryView.setAppliedAmountListener(new Function0() { // from class: p30.t6
                        public final Object invoke() {
                            return com.disney.wdpro.paymentsui.fragments.k.x3(storedValueSummaryView);
                        }
                    });
                    storedValueSummaryView.setAppliedAmountListener(new Function0() { // from class: p30.u6
                        public final Object invoke() {
                            return com.disney.wdpro.paymentsui.fragments.k.y3(storedValueSummaryView);
                        }
                    });
                    storedValueSummaryView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                    storedValueSummaryView.setSummaryViewListener(this.storedValueSummaryViewListener);
                    Map<String, String> map = this.images;
                    if (map == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("images");
                        map = null;
                    }
                    String str = map.get("GIFT_CARD");
                    if (str != null) {
                        StoredValueSummaryView.O(storedValueSummaryView, displayCard, str, zW, false, 8, null);
                    }
                    storedValueSummaryView.J();
                    if (displayCard.getIsDeclined()) {
                        storedValueSummaryView.I(bVar);
                    }
                    storedValueSummaryView.B(!displayCard.getValidated(), new Function0() { // from class: p30.v6
                        public final Object invoke() {
                            return com.disney.wdpro.paymentsui.fragments.k.z3(displayCard, this);
                        }
                    });
                    np.l lVar3 = get_binding();
                    if (lVar3 != null && (linearLayout2 = lVar3.storedValueCardContainer) != null) {
                        linearLayout2.addView(storedValueSummaryView);
                    }
                    if (storedValueSummaryView.getShouldFocusOnCVV()) {
                        DisneyEditText disneyEditText = storedValueSummaryView.getBinding().cvvInputTxt;
                        if (disneyEditText != null && disneyEditText.isAttachedToWindow()) {
                            disneyEditText.requestFocus();
                        }
                        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new g(storedValueSummaryView, null), 3, (Object) null);
                    }
                } else {
                    boolean zX = t30.e.INSTANCE.x().x();
                    Context contextRequireContext2 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                    final StoredValueSummaryView storedValueSummaryView2 = new StoredValueSummaryView(contextRequireContext2, null);
                    storedValueSummaryView2.setAppliedAmountListener(new Function0() { // from class: p30.w6
                        public final Object invoke() {
                            return com.disney.wdpro.paymentsui.fragments.k.A3(storedValueSummaryView2);
                        }
                    });
                    storedValueSummaryView2.setAppliedAmountListener(new Function0() { // from class: p30.x6
                        public final Object invoke() {
                            return com.disney.wdpro.paymentsui.fragments.k.B3(storedValueSummaryView2);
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
                        StoredValueSummaryView.O(storedValueSummaryView2, displayCard, str2, zX, false, 8, null);
                    }
                    storedValueSummaryView2.K();
                    if (displayCard.getIsDeclined()) {
                        storedValueSummaryView2.I(g30.b.SV);
                    }
                    storedValueSummaryView2.B(!displayCard.getValidated(), new Function0() { // from class: p30.y6
                        public final Object invoke() {
                            return com.disney.wdpro.paymentsui.fragments.k.C3(displayCard, this);
                        }
                    });
                    np.l lVar4 = get_binding();
                    if (lVar4 != null && (linearLayout3 = lVar4.storedValueCardContainer) != null) {
                        linearLayout3.addView(storedValueSummaryView2);
                    }
                }
            }
            np.l lVar5 = get_binding();
            if (lVar5 != null && (linearLayout = lVar5.svCardImageLayout) != null) {
                linearLayout.setVisibility(8);
            }
            k4(companionB0, cards);
        }
        if (shouldRerunPrice) {
            v30.c cVar3 = this.viewModel;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                cVar2 = cVar3;
            }
            cVar2.X0();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    static /* synthetic */ void w3(k kVar, List list, boolean z, int i2, Object obj) throws NoWhenBranchMatchedException, IOException {
        if ((i2 & 2) != 0) {
            z = true;
        }
        kVar.v3(list, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x3(StoredValueSummaryView storedValueSummaryView) {
        storedValueSummaryView.y();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y3(StoredValueSummaryView storedValueSummaryView) {
        storedValueSummaryView.y();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z3(DisplayCard displayCard, k kVar) {
        t30.e.INSTANCE.Y();
        displayCard.C(true);
        kVar.c4(displayCard);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.t.b
    public void F() {
        FrameLayout frameLayout;
        np.l lVar = get_binding();
        if (lVar != null && (frameLayout = lVar.walletConsentContainer) != null) {
            frameLayout.setVisibility(8);
        }
        this.shouldLoadDvic = false;
        getChildFragmentManager().h1();
        b bVar = this.onPaymentCheckoutNavigationListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            bVar = null;
        }
        bVar.F();
    }

    public final void X3(g30.a cardType, boolean lock) {
        g30.a aVar;
        boolean z;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        v30.c cVar = this.viewModel;
        b bVar = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        List list = (List) cVar.i0().getValue();
        if (list == null) {
            return;
        }
        v30.c cVar2 = this.viewModel;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar2 = null;
        }
        v30.c cVar3 = this.viewModel;
        if (cVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar3 = null;
        }
        if (!t30.j.e(cVar2, list, cVar3.b0())) {
            return;
        }
        if (this.isNestedFlow) {
            b bVar2 = this.onPaymentCheckoutNavigationListener;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                bVar2 = null;
            }
            Map<String, String> map2 = this.images;
            if (map2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("images");
                map2 = null;
            }
            bVar2.t0(map2);
            Map<String, String> map3 = this.analyticsContextMap;
            n30.c cVar4 = n30.c.disneycardadd;
            b bVar3 = this.onPaymentCheckoutNavigationListener;
            if (bVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            } else {
                bVar = bVar3;
            }
            g0.t(map3, cVar4, bVar);
            return;
        }
        Map<String, String> map4 = this.analyticsContextMap;
        n30.c cVar5 = n30.c.disneycardadd;
        b bVar4 = this.onPaymentCheckoutNavigationListener;
        if (bVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            bVar4 = null;
        }
        g0.t(map4, cVar5, bVar4);
        try {
            AddStoredValueActivity.Companion aVar2 = AddStoredValueActivity.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Map<String, String> map5 = this.images;
            if (map5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("images");
                map5 = null;
            }
            aVar = cardType;
            z = lock;
            try {
                startActivityForResult(aVar2.b(contextRequireContext, map5, this.analyticsService, aVar, z), 2319, (Bundle) null);
            } catch (Exception unused) {
                AddStoredValueActivity.Companion aVar3 = AddStoredValueActivity.INSTANCE;
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                Map<String, String> map6 = this.images;
                if (map6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("images");
                    map = null;
                } else {
                    map = map6;
                }
                startActivityForResult(aVar3.b(contextRequireContext2, map, null, aVar, z), 2319, (Bundle) null);
            }
        } catch (Exception unused2) {
            aVar = cardType;
            z = lock;
        }
    }

    public final void Y3(boolean open) {
        np.l lVar;
        FrameLayout frameLayout;
        hideKeyboard();
        if (!t30.e.INSTANCE.G() && (lVar = get_binding()) != null && (frameLayout = lVar.walletConsentContainer) != null) {
            frameLayout.setVisibility(8);
        }
        v30.c cVar = this.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        cVar.t1(open);
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new i(open, null), 3, (Object) null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.t.b
    public void a(n30.c event, Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        b bVar = this.onPaymentCheckoutNavigationListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            bVar = null;
        }
        bVar.a(event, contextMap);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.t.b
    public /* bridge */ void b(String str) {
        super.b(str);
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public final v30.d h3() {
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void hideKeyboard() {
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new f(null), 3, (Object) null);
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        v30.c cVar = null;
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
                Serializable serializableExtra = data.getSerializableExtra("paymentCard");
                DisplayCard displayCard = serializableExtra instanceof DisplayCard ? (DisplayCard) serializableExtra : null;
                if (displayCard != null) {
                    r4(this, displayCard, false, 2, null);
                    return;
                }
                return;
            }
            return;
        }
        if (data == null || resultCode == 1971) {
            return;
        }
        Serializable serializableExtra2 = data.getSerializableExtra("paymentCard");
        DisplayCard displayCard2 = serializableExtra2 instanceof DisplayCard ? (DisplayCard) serializableExtra2 : null;
        if (displayCard2 != null) {
            v30.c cVar2 = this.viewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar2 = null;
            }
            cVar2.j1();
            this.shouldLoadDvic = false;
            v30.c cVar3 = this.viewModel;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar3 = null;
            }
            cVar3.K(displayCard2, true, true);
            v30.c cVar4 = this.viewModel;
            if (cVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                cVar = cVar4;
            }
            cVar.P(displayCard2);
        }
    }

    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        b parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (parentFragment instanceof b) {
                this.onPaymentCheckoutNavigationListener = parentFragment;
                return;
            }
            throw new RuntimeException(context + " must implement onPaymentCheckoutNavigationListener");
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        v30.c cVar;
        super.onCreate(savedInstanceState);
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        h3();
        this.viewModel = (v30.c) v1.d(rVarRequireActivity, (u1.c) null).a(v30.c.class);
        Bundle arguments = getArguments();
        if (arguments != null) {
            v30.c cVar2 = this.viewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar2 = null;
            }
            cVar2.p1(true);
            v30.c cVar3 = this.viewModel;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar = null;
            } else {
                cVar = cVar3;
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
            cVar.c1(str, str2, str3, str4, string5);
            Serializable serializable = arguments.getSerializable("clientInterface");
            Class<s30.a> cls = serializable instanceof Class ? (Class) serializable : null;
            if (cls != null) {
                this.analyticsService = cls;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Button button;
        Button button2;
        Loader loader;
        Loader loader2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        v30.c cVar = null;
        Serializable serializable = arguments != null ? arguments.getSerializable("displayStlye") : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.constants.PaymentDisplayType");
        this.displayStyle = (n30.a) serializable;
        this._binding = np.l.c(inflater, container, false);
        np.l lVar = get_binding();
        LinearLayout linearLayoutB = lVar != null ? lVar.b() : null;
        this.keyboardUtil = new v80.s(requireActivity(), new v80.s.a() { // from class: p30.g6
            public final void a(boolean z) {
                com.disney.wdpro.paymentsui.fragments.k.G3(this.a, z);
            }
        });
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            this.isNestedFlow = arguments2.getBoolean("displayAsNested");
            boolean z = arguments2.getBoolean("useLoader");
            if (z) {
                np.l lVar2 = get_binding();
                if (lVar2 != null && (loader2 = lVar2.loadingCardSpinner) != null) {
                    loader2.setVisibility(0);
                }
            } else {
                if (z) {
                    throw new NoWhenBranchMatchedException();
                }
                np.l lVar3 = get_binding();
                if (lVar3 != null && (loader = lVar3.loadingCardSpinner) != null) {
                    loader.setVisibility(4);
                }
            }
        }
        v30.c cVar2 = this.viewModel;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar2 = null;
        }
        cVar2.x0().observe(getViewLifecycleOwner(), new z(new Function1() { // from class: p30.e7
            public final Object invoke(Object obj) {
                return com.disney.wdpro.paymentsui.fragments.k.N3(this.a, (com.disney.wdpro.payments.models.m) obj);
            }
        }));
        v30.c cVar3 = this.viewModel;
        if (cVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar3 = null;
        }
        cVar3.w0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.f7
            public final void onChanged(Object obj) {
                com.disney.wdpro.paymentsui.fragments.k.O3(this.a, (Throwable) obj);
            }
        });
        t30.e.INSTANCE.n0(4);
        v30.c cVar4 = this.viewModel;
        if (cVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar4 = null;
        }
        cVar4.A0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.g7
            public final void onChanged(Object obj) {
                com.disney.wdpro.paymentsui.fragments.k.P3(this.a, (com.disney.wdpro.payments.models.n) obj);
            }
        });
        v30.c cVar5 = this.viewModel;
        if (cVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar5 = null;
        }
        cVar5.h1().observe(getViewLifecycleOwner(), new l(new Function1() { // from class: p30.h7
            public final Object invoke(Object obj) {
                return com.disney.wdpro.paymentsui.fragments.k.Q3(this.a, (Double) obj);
            }
        }));
        v30.c cVar6 = this.viewModel;
        if (cVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar6 = null;
        }
        cVar6.h0().observe(getViewLifecycleOwner(), new l(new Function1() { // from class: p30.i7
            public final Object invoke(Object obj) {
                return com.disney.wdpro.paymentsui.fragments.k.R3(this.a, (List) obj);
            }
        }));
        v30.c cVar7 = this.viewModel;
        if (cVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar7 = null;
        }
        cVar7.I0().observe(getViewLifecycleOwner(), new l(new Function1() { // from class: p30.h6
            public final Object invoke(Object obj) {
                return com.disney.wdpro.paymentsui.fragments.k.S3(this.a, (List) obj);
            }
        }));
        v30.c cVar8 = this.viewModel;
        if (cVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar8 = null;
        }
        cVar8.i0().observe(getViewLifecycleOwner(), new l(new Function1() { // from class: p30.i6
            public final Object invoke(Object obj) {
                return com.disney.wdpro.paymentsui.fragments.k.T3(this.a, (List) obj);
            }
        }));
        v30.c cVar9 = this.viewModel;
        if (cVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar9 = null;
        }
        cVar9.k0().observe(getViewLifecycleOwner(), new l(new Function1() { // from class: p30.j6
            public final Object invoke(Object obj) {
                return com.disney.wdpro.paymentsui.fragments.k.H3(this.a, (DisplayCard) obj);
            }
        }));
        v30.c cVar10 = this.viewModel;
        if (cVar10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar10 = null;
        }
        cVar10.B0().observe(getViewLifecycleOwner(), new l(new Function1() { // from class: p30.k6
            public final Object invoke(Object obj) {
                return com.disney.wdpro.paymentsui.fragments.k.I3(this.a, (Throwable) obj);
            }
        }));
        v30.c cVar11 = this.viewModel;
        if (cVar11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            cVar = cVar11;
        }
        cVar.y0().observe(getViewLifecycleOwner(), new l(new Function1() { // from class: p30.r6
            public final Object invoke(Object obj) {
                return com.disney.wdpro.paymentsui.fragments.k.J3(this.a, (Boolean) obj);
            }
        }));
        np.l lVar4 = get_binding();
        if (lVar4 != null && (button2 = lVar4.addCreditCardToWalletButton) != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: p30.b7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.k.K3(this.a, view);
                }
            });
        }
        np.l lVar5 = get_binding();
        if (lVar5 != null && (button = lVar5.addStoredValueCardButton) != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: p30.c7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.k.L3(this.a, view);
                }
            });
        }
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            this.deleteWarning = new t30.p(activity);
        }
        if (linearLayoutB != null) {
            linearLayoutB.setOnTouchListener(new View.OnTouchListener() { // from class: p30.d7
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return com.disney.wdpro.paymentsui.fragments.k.M3(this.a, view, motionEvent);
                }
            });
        }
        return linearLayoutB;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public void onResume() throws ParseException {
        super.onResume();
        v80.s sVar = this.keyboardUtil;
        v30.c cVar = null;
        if (sVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keyboardUtil");
            sVar = null;
        }
        sVar.f();
        v30.c cVar2 = this.viewModel;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar2 = null;
        }
        cVar2.n1();
        d3();
        F3();
        v30.c cVar3 = this.viewModel;
        if (cVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar3 = null;
        }
        DisplayCard displayCard = (DisplayCard) cVar3.k0().getValue();
        if (displayCard != null) {
            v30.c cVar4 = this.viewModel;
            if (cVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                cVar = cVar4;
            }
            if (cVar.getSessionLoaded()) {
                t30.e eVar = t30.e.INSTANCE;
                if (!eVar.x().e() || eVar.M() || eVar.L()) {
                    return;
                }
                o3(displayCard, this.shouldLoadDvic);
            }
        }
    }

    public final void q4(DisplayCard displayCard, boolean initialLoad) {
        v30.c cVar;
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        g30.b issuer = displayCard.getIssuer();
        int i2 = issuer == null ? -1 : c.$EnumSwitchMapping$0[issuer.ordinal()];
        v30.c cVar2 = null;
        if (i2 == 1) {
            if (initialLoad) {
                v30.c cVar3 = this.viewModel;
                if (cVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    cVar3 = null;
                }
                v30.c.E1(cVar3, displayCard, false, 2, null);
            }
            v30.c cVar4 = this.viewModel;
            if (cVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                cVar2 = cVar4;
            }
            cVar2.N(displayCard);
            return;
        }
        if (i2 != 2) {
            v30.c cVar5 = this.viewModel;
            if (cVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar = null;
            } else {
                cVar = cVar5;
            }
            v30.c.L(cVar, displayCard, false, false, 6, null);
            return;
        }
        if (initialLoad) {
            v30.c cVar6 = this.viewModel;
            if (cVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar6 = null;
            }
            v30.c.E1(cVar6, displayCard, false, 2, null);
        }
        v30.c cVar7 = this.viewModel;
        if (cVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            cVar2 = cVar7;
        }
        cVar2.N(displayCard);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.t.b
    public void t() {
        FrameLayout frameLayout;
        np.l lVar = get_binding();
        if (lVar != null && (frameLayout = lVar.walletConsentContainer) != null) {
            frameLayout.setVisibility(8);
        }
        t30.e.INSTANCE.j0(false);
        this.shouldLoadDvic = false;
        getChildFragmentManager().h1();
        b bVar = this.onPaymentCheckoutNavigationListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            bVar = null;
        }
        bVar.t();
    }
}
