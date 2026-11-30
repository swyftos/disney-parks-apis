package com.disney.wdpro.paymentsui.fragments;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Html;
import android.text.InputFilter;
import android.text.method.LinkMovementMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.f0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.lifecycle.x;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.paymentsui.view.input.ShopDisneyContentAwareTextField;
import com.disney.wdpro.paymentsui.view.input.ShopDisneyFloatLabelTextField;
import com.microblink.blinkcard.entities.Entity;
import com.microblink.blinkcard.entities.recognizers.Recognizer;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.entities.recognizers.blinkcard.BlinkCardRecognizer;
import com.microblink.blinkcard.intent.BaseIntentTransferable;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import r30.DisplayCard;
import t30.d0;
import t30.g0;
import t30.v;
import t30.w;
import t30.z;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000¿\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n*\u0001f\u0018\u0000 s2\u00020\u0001:\u0002tuB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0013\u0010\u0011\u001a\u00020\u0007*\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020 H\u0002¢\u0006\u0004\b%\u0010#J\u000f\u0010&\u001a\u00020 H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b(\u0010\u0003J-\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010*\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b0\u00101J\u0019\u00102\u001a\u00020\u00072\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0007H\u0016¢\u0006\u0004\b4\u0010\u0003J\u000f\u00105\u001a\u00020\u0007H\u0016¢\u0006\u0004\b5\u0010\u0003J)\u0010;\u001a\u00020\u00072\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u0002062\b\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b;\u0010<R\u0018\u0010=\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010?\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010B\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010E\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010H\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010K\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010N\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010Q\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010T\u001a\u00020S8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010UR\"\u0010W\u001a\u00020V8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u0016\u0010]\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010_\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010^R\u0016\u0010`\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010^R\u0016\u0010a\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010^R\u0016\u0010b\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010^R\u0016\u0010c\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010^R\u0018\u0010d\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010g\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010k\u001a\u0004\u0018\u00010\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bi\u0010jR\"\u0010m\u001a\u00020l8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010r¨\u0006v"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/d;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "", "Lcom/disney/wdpro/payments/models/g;", "newParameters", "", "R3", "([Lcom/disney/wdpro/payments/models/g;)V", "Lr30/b;", "card", "X2", "(Lr30/b;)V", "g3", "inject", "Lnp/h;", "Y2", "(Lnp/h;)V", "y3", "a3", "h3", "x3", "b3", "Lcom/disney/wdpro/paymentsui/view/input/ShopDisneyFloatLabelTextField;", "input", "c3", "(Lcom/disney/wdpro/paymentsui/view/input/ShopDisneyFloatLabelTextField;)V", "Lcom/disney/wdpro/payments/models/a;", "address", "Q3", "(Lcom/disney/wdpro/payments/models/a;)V", "", "pan", "Z2", "(Ljava/lang/String;)V", "date", "d3", "getAnalyticsPageName", "()Ljava/lang/String;", "onDestroyView", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onDestroy", "onResume", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "_binding", "Lnp/h;", "cameraVisibility", "I", "", "enableMicroBlink", "Ljava/lang/Boolean;", "Lcom/microblink/blinkcard/entities/recognizers/RecognizerBundle;", "mRecognizerBundle", "Lcom/microblink/blinkcard/entities/recognizers/RecognizerBundle;", "Lcom/microblink/blinkcard/entities/recognizers/blinkcard/BlinkCardRecognizer;", "mRecognizer", "Lcom/microblink/blinkcard/entities/recognizers/blinkcard/BlinkCardRecognizer;", "Lcom/disney/wdpro/paymentsui/fragments/d$b;", "onPaymentAddEditCreditNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/d$b;", "Lv30/a;", "creditCardEntryViewModel", "Lv30/a;", "Lv30/c;", "paymentViewModel", "Lv30/c;", "Lt30/p;", "navigationWarning", "Lt30/p;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "keyDel", "Z", "dateKeyDel", "removingSpace", "removingSlash", "inLineView", "initialized", "tempCard", "Lr30/b;", "com/disney/wdpro/paymentsui/fragments/d$d", "nameFilter", "Lcom/disney/wdpro/paymentsui/fragments/d$d;", "e3", "()Lnp/h;", "binding", "Lv30/d;", "payViewModelFactory", "Lv30/d;", "f3", "()Lv30/d;", "setPayViewModelFactory", "(Lv30/d;)V", "Companion", "a", "b", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nAddEditCreditCompactFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddEditCreditCompactFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment\n+ 2 FragmentUtils.kt\ncom/disney/wdpro/paymentsui/utils/FragmentUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1021:1\n25#2,11:1022\n52#2:1033\n52#2:1034\n1#3:1035\n*S KotlinDebug\n*F\n+ 1 AddEditCreditCompactFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment\n*L\n224#1:1022,11\n225#1:1033\n226#1:1034\n*E\n"})
public final class d extends com.disney.wdpro.commons.f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private np.h _binding;
    private int cameraVisibility;
    private v30.a creditCardEntryViewModel;
    private boolean dateKeyDel;
    private Boolean enableMicroBlink;
    private boolean inLineView;
    private boolean initialized;
    private boolean keyDel;
    private BlinkCardRecognizer mRecognizer;
    private RecognizerBundle mRecognizerBundle;
    private final C0029d nameFilter = new C0029d();
    private t30.p navigationWarning;
    private b onPaymentAddEditCreditNavigationListener;
    private v30.c paymentViewModel;
    private boolean removingSlash;
    private boolean removingSpace;
    private DisplayCard tempCard;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.fragments.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/d$a;", "", "<init>", "()V", "Lr30/b;", "displayCard", "pendingNewRewardsCard", "", "title", "Lcom/disney/wdpro/paymentsui/fragments/d;", "a", "(Lr30/b;Lr30/b;Ljava/lang/String;)Lcom/disney/wdpro/paymentsui/fragments/d;", "CARD_TO_EDIT_KEY", "Ljava/lang/String;", "PENDING_NEW_REWARDS_CARD_KEY", "CUSTOM_TITLE_KEY", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ d b(Companion companion, DisplayCard displayCard, DisplayCard displayCard2, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                displayCard = null;
            }
            if ((i & 2) != 0) {
                displayCard2 = null;
            }
            if ((i & 4) != 0) {
                str = null;
            }
            return companion.a(displayCard, displayCard2, str);
        }

        public final d a(DisplayCard displayCard, DisplayCard pendingNewRewardsCard, String title) {
            d dVar = new d();
            Bundle bundle = new Bundle();
            bundle.putSerializable("CARD_TO_EDIT_KEY", displayCard);
            bundle.putSerializable("PENDING_NEW_REWARDS_CARD_KEY", pendingNewRewardsCard);
            bundle.putString("CUSTOM_TITLE_KEY", title);
            dVar.setArguments(bundle);
            return dVar;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H&¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0019H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0011J\u000f\u0010\u001e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u0011J\u0017\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b!\u0010\"¨\u0006#À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/d$b;", "Lt30/v;", "Lr30/b;", "displayCard", "", "G", "(Lr30/b;)V", "R", "", "title", "b", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/payments/models/a;", "address", "h2", "(Lcom/disney/wdpro/payments/models/a;)V", "O1", "()V", "navigateBack", "", "loading", "i", "(Z)V", "Ln30/c;", "event", "", "contextMap", "a", "(Ln30/c;Ljava/util/Map;)V", "y", "q", "", "height", "P0", "(I)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface b extends v {
        void G(DisplayCard displayCard);

        void O1();

        void P0(int height);

        void R(DisplayCard displayCard);

        void a(n30.c event, Map<String, String> contextMap);

        default void b(String title) {
            Intrinsics.checkNotNullParameter(title, "title");
        }

        void h2(com.disney.wdpro.payments.models.a address);

        default void i(boolean loading) {
        }

        void navigateBack();

        default void q() {
        }

        default void y() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$addCreditCard$3", f = "AddEditCreditCompactFragment.kt", i = {}, l = {141}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class a extends FunctionReferenceImpl implements Function1<com.disney.wdpro.payments.models.g[], Unit> {
            a(Object obj) {
                super(1, obj, d.class, "updateWalletViewModel", "updateWalletViewModel([Lcom/disney/wdpro/payments/models/FraudParameter;)V", 0);
            }

            public final void a(com.disney.wdpro.payments.models.g[] gVarArr) {
                Intrinsics.checkNotNullParameter(gVarArr, "p0");
                ((d) ((CallableReference) this).receiver).R3(gVarArr);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((com.disney.wdpro.payments.models.g[]) obj);
                return Unit.INSTANCE;
            }
        }

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                t30.e eVar = t30.e.INSTANCE;
                x xVarA = f0.a(d.this);
                v30.c cVar = d.this.paymentViewModel;
                if (cVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    cVar = null;
                }
                this.label = 1;
                if (eVar.a0(xVarA, cVar.getSessionToken(), new a(d.this), new com.disney.wdpro.payments.models.g[0], this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.fragments.d$d, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/fragments/d$d", "Lcom/disney/wdpro/support/input/filter/d;", "", "c", "", "isCharAllowed", "(C)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class C0029d extends com.disney.wdpro.support.input.filter.d {
        C0029d() {
        }

        protected boolean isCharAllowed(char c) {
            return Character.isLetter(c) || c == ' ' || c == '\'' || c == '-';
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/fragments/d$e", "Lcom/disney/wdpro/support/input/validation/a;", "", "input", "", "validate", "(Ljava/lang/String;)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class e extends com.disney.wdpro.support.input.validation.a {
        e(String str) {
            super(str);
        }

        public boolean validate(String input) {
            return t30.e.INSTANCE.t0(input);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/fragments/d$f", "Lcom/disney/wdpro/support/input/validation/a;", "", "input", "", "validate", "(Ljava/lang/String;)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class f extends com.disney.wdpro.support.input.validation.a {
        f(String str) {
            super(str);
        }

        public boolean validate(String input) {
            return t30.e.INSTANCE.s0(input);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/fragments/d$g", "Lcom/disney/wdpro/support/input/validation/a;", "", "input", "", "validate", "(Ljava/lang/String;)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class g extends com.disney.wdpro.support.input.validation.a {
        g(String str) {
            super(str);
        }

        public boolean validate(String input) {
            return t30.e.INSTANCE.r0(input);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/fragments/d$h", "Lcom/disney/wdpro/support/input/validation/a;", "", "input", "", "validate", "(Ljava/lang/String;)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class h extends com.disney.wdpro.support.input.validation.a {
        h(String str) {
            super(str);
        }

        public boolean validate(String input) {
            String strReplace$default;
            return (input == null || (strReplace$default = StringsKt.replace$default(input, " ", "", false, 4, (Object) null)) == null || strReplace$default.length() <= 0) ? false : true;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/fragments/d$i", "Lcom/disney/wdpro/support/input/validation/a;", "", "input", "", "validate", "(Ljava/lang/String;)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class i extends com.disney.wdpro.support.input.validation.a {
        i(String str) {
            super(str);
        }

        public boolean validate(String input) {
            return t30.e.INSTANCE.B0(input);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/fragments/d$j", "Lcom/disney/wdpro/support/input/validation/a;", "", "input", "", "validate", "(Ljava/lang/String;)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class j extends com.disney.wdpro.support.input.validation.a {
        j(String str) {
            super(str);
        }

        public boolean validate(String input) {
            boolean z = false;
            if (input == null) {
                return false;
            }
            int length = input.length();
            if (4 <= length && length < 7) {
                z = true;
            }
            return !z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A3(d dVar, View view) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        b bVar = dVar.onPaymentAddEditCreditNavigationListener;
        v30.a aVar = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            bVar = null;
        }
        v30.a aVar2 = dVar.creditCardEntryViewModel;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            aVar2 = null;
        }
        g0.f(linkedHashMap, bVar, aVar2.o0());
        v30.a aVar3 = dVar.creditCardEntryViewModel;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
        } else {
            aVar = aVar3;
        }
        aVar.x0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B3(d dVar, View view) {
        dVar.x3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C3(np.h hVar, View view) {
        hVar.creditCardNumberField.requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D3(np.h hVar, d dVar, Throwable th) {
        if (th != null) {
            hVar.cardIssuerImage.setVisibility(8);
            hVar.scanCardImage.setVisibility(dVar.cameraVisibility);
            v30.a aVar = dVar.creditCardEntryViewModel;
            b bVar = null;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar = null;
            }
            if (!Intrinsics.areEqual(aVar.getErrorCodeFromBackend(), "400")) {
                b bVar2 = dVar.onPaymentAddEditCreditNavigationListener;
                if (bVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                } else {
                    bVar = bVar2;
                }
                bVar.j0("", "", th);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((com.disney.wdpro.commons.f) dVar).crashHelper.recordCustomEvent("Failed to Tokenize CC", "Tokenize failure", linkedHashMap);
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = hVar.creditCardNumberField;
            shopDisneyContentAwareTextField.M(true);
            Context contextRequireContext = dVar.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            shopDisneyContentAwareTextField.setErrorMessage(t30.f0.d(contextRequireContext, "payment_credit_card_num_error"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E3(np.h hVar, d dVar, String str) {
        hVar.storedCardTandcError.setVisibility(8);
        hVar.creditCardNumberField.setText(str);
        v30.a aVar = dVar.creditCardEntryViewModel;
        v30.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            aVar = null;
        }
        if (!aVar.getEditMode()) {
            v30.c cVar = dVar.paymentViewModel;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar = null;
            }
            v30.a aVar3 = dVar.creditCardEntryViewModel;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar3 = null;
            }
            if (t30.x.c(cVar, aVar3)) {
                v30.a aVar4 = dVar.creditCardEntryViewModel;
                if (aVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                } else {
                    aVar2 = aVar4;
                }
                aVar2.y0(true);
                hVar.cardIssuerImage.setVisibility(8);
                ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = hVar.creditCardNumberField;
                t30.e.INSTANCE.p();
                Context contextRequireContext = dVar.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                shopDisneyContentAwareTextField.setErrorMessage(t30.f0.d(contextRequireContext, "payment_duplicate_error"));
                shopDisneyContentAwareTextField.M(true);
                return;
            }
        }
        v30.a aVar5 = dVar.creditCardEntryViewModel;
        if (aVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            aVar5 = null;
        }
        aVar5.y0(false);
        hVar.creditCardNumberField.setHelperText(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F3(np.h hVar, d dVar, g30.b bVar) {
        if (bVar == null) {
            hVar.cardIssuerImage.setVisibility(8);
            hVar.scanCardImage.setVisibility(dVar.cameraVisibility);
            return;
        }
        String lowerCase = bVar.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        t30.e eVar = t30.e.INSTANCE;
        Map<String, String> mapM = eVar.m("s");
        v30.a aVar = dVar.creditCardEntryViewModel;
        v30.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            aVar = null;
        }
        Boolean bool = (Boolean) aVar.m0().getValue();
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        if (!Intrinsics.areEqual(lowerCase, "vis")) {
            ImageView imageView = hVar.cardIssuerImage;
            Intrinsics.checkNotNullExpressionValue(imageView, "cardIssuerImage");
            d0.a(imageView, mapM.get(lowerCase));
            hVar.cardIssuerImage.setVisibility(0);
            hVar.scanCardImage.setVisibility(8);
        } else if (Intrinsics.areEqual(lowerCase, "vis")) {
            if (zBooleanValue) {
                ImageView imageView2 = hVar.cardIssuerImage;
                Intrinsics.checkNotNullExpressionValue(imageView2, "cardIssuerImage");
                d0.a(imageView2, mapM.get("dvis"));
            } else {
                ImageView imageView3 = hVar.cardIssuerImage;
                Intrinsics.checkNotNullExpressionValue(imageView3, "cardIssuerImage");
                d0.a(imageView3, mapM.get("vis"));
            }
            hVar.cardIssuerImage.setVisibility(0);
            hVar.scanCardImage.setVisibility(8);
        } else {
            hVar.cardIssuerImage.setVisibility(8);
            hVar.scanCardImage.setVisibility(dVar.cameraVisibility);
        }
        if (bVar == g30.b.AMX) {
            hVar.creditSecurityCodeField.getEditText().setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(4)});
        } else {
            hVar.creditSecurityCodeField.getEditText().setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(3)});
        }
        if (zBooleanValue ? eVar.A0("dvis") : eVar.A0(lowerCase)) {
            v30.a aVar3 = dVar.creditCardEntryViewModel;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            } else {
                aVar2 = aVar3;
            }
            aVar2.G();
            return;
        }
        boolean zA0 = eVar.A0("dvis");
        int iB = eVar.o().b();
        if (zA0 && iB == 1) {
            b bVar2 = dVar.onPaymentAddEditCreditNavigationListener;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                bVar2 = null;
            }
            Context contextRequireContext = dVar.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            String strD = t30.f0.d(contextRequireContext, "payment_issuer_error");
            eVar.p();
            bVar2.j0(strD, "", null);
            return;
        }
        b bVar3 = dVar.onPaymentAddEditCreditNavigationListener;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            bVar3 = null;
        }
        Context contextRequireContext2 = dVar.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        String strD2 = t30.f0.d(contextRequireContext2, "payment_issuer_error");
        eVar.p();
        bVar3.j0(strD2, "", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G3(np.h hVar, Boolean bool) {
        if (bool != null) {
            hVar.creditSavePaymentCard.setEnabled(bool.booleanValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H3(d dVar, View view) {
        b bVar = dVar.onPaymentAddEditCreditNavigationListener;
        b bVar2 = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            bVar = null;
        }
        bVar.a(n30.c.AddCard_Scan, MapsKt.emptyMap());
        b bVar3 = dVar.onPaymentAddEditCreditNavigationListener;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
        } else {
            bVar2 = bVar3;
        }
        bVar2.y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I3(d dVar, Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "it");
        b bVar = dVar.onPaymentAddEditCreditNavigationListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            bVar = null;
        }
        bVar.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J3(d dVar, Throwable th) {
        Intrinsics.checkNotNullParameter(th, "it");
        b bVar = dVar.onPaymentAddEditCreditNavigationListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            bVar = null;
        }
        bVar.j0(t30.f0.f(dVar, "payment_failure_to_save"), t30.f0.f(dVar, "pleaseReviewFields"), th);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K3(d dVar, Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "it");
        b bVar = dVar.onPaymentAddEditCreditNavigationListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            bVar = null;
        }
        bVar.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L3(d dVar, DisplayCard displayCard) {
        if (displayCard != null) {
            dVar.X2(displayCard);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0046  */
    /* JADX WARN: Code duplicated, block: B:22:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:26:0x0056  */
    public static final Unit M3(d dVar, View view) {
        b bVar;
        v30.a aVar;
        Intrinsics.checkNotNullParameter(view, "it");
        b bVar2 = dVar.onPaymentAddEditCreditNavigationListener;
        v30.a aVar2 = null;
        b bVar3 = null;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            bVar2 = null;
        }
        bVar2.a(n30.c.EditBillingAddress, MapsKt.emptyMap());
        v30.c cVar = dVar.paymentViewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar = null;
        }
        if (cVar.b1()) {
            v30.a aVar3 = dVar.creditCardEntryViewModel;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar3 = null;
            }
            if (aVar3.getEditMode()) {
                bVar = dVar.onPaymentAddEditCreditNavigationListener;
                if (bVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                    bVar = null;
                }
                aVar = dVar.creditCardEntryViewModel;
                if (aVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                } else {
                    aVar2 = aVar;
                }
                bVar.h2((com.disney.wdpro.payments.models.a) aVar2.c0().getValue());
            } else {
                b bVar4 = dVar.onPaymentAddEditCreditNavigationListener;
                if (bVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                } else {
                    bVar3 = bVar4;
                }
                bVar3.O1();
            }
        } else {
            bVar = dVar.onPaymentAddEditCreditNavigationListener;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                bVar = null;
            }
            aVar = dVar.creditCardEntryViewModel;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            } else {
                aVar2 = aVar;
            }
            bVar.h2((com.disney.wdpro.payments.models.a) aVar2.c0().getValue());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N3(Function1 function1, View view) {
        function1.invoke(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O3(Function1 function1, View view) {
        function1.invoke(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P3(Function1 function1, View view) {
        function1.invoke(view);
    }

    private final void Q3(com.disney.wdpro.payments.models.a address) {
        np.h hVar = get_binding();
        if (hVar == null || address.g()) {
            return;
        }
        hVar.displayBillingAddressLayout.setVisibility(0);
        hVar.addNewAddressButton.setVisibility(8);
        TextView textView = hVar.billingButtonLineOne;
        if (textView != null) {
            textView.setText(address.a());
        }
        TextView textView2 = hVar.billingButtonLineTwo;
        if (textView2 != null) {
            textView2.setText(address.c() + ", " + address.f() + " " + address.e());
        }
        LinearLayout linearLayout = hVar.addBillingAddressLayout;
        if (linearLayout != null) {
            String strA = address.a();
            if (strA == null) {
                strA = "";
            }
            linearLayout.setContentDescription(t30.f0.g(this, "payment_billing_address_content", new Regex("[0-9](?!$)").replace(strA, "$0 "), address.c() + ", " + address.f() + " " + address.e()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R3(com.disney.wdpro.payments.models.g[] newParameters) {
        DisplayCard displayCard = this.tempCard;
        if (displayCard != null) {
            v30.c cVar = this.paymentViewModel;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar = null;
            }
            cVar.z1(displayCard, Long.valueOf(t30.e.INSTANCE.I()), (com.disney.wdpro.payments.models.g[]) Arrays.copyOf(newParameters, newParameters.length));
        }
    }

    private final void X2(DisplayCard card) {
        Bundle arguments = getArguments();
        b bVar = null;
        Serializable serializable = arguments != null ? arguments.getSerializable("PENDING_NEW_REWARDS_CARD_KEY") : null;
        DisplayCard displayCard = serializable instanceof DisplayCard ? (DisplayCard) serializable : null;
        if (displayCard != null) {
            v30.c cVar = this.paymentViewModel;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar = null;
            }
            cVar.i1();
            v30.c cVar2 = this.paymentViewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar2 = null;
            }
            cVar2.N(displayCard);
        }
        boolean z = false;
        if (card.getIsCardOnFile()) {
            com.disney.wdpro.payments.models.c details = card.getDetails();
            details.g0(true);
            details.j(true);
            details.i(card.getIssuer());
            details.J(card.getDisplayNumber());
            String strQ = card.getDetails().q();
            Intrinsics.checkNotNullExpressionValue(strQ, "getExprDate(...)");
            details.P(StringsKt.replace$default(t30.d.h(strQ), "/", "", false, 4, (Object) null));
            this.tempCard = card;
            if (t30.e.INSTANCE.x().z()) {
                kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (r0) null, new c(null), 3, (Object) null);
                return;
            } else {
                R3(new com.disney.wdpro.payments.models.g[0]);
                return;
            }
        }
        v30.c cVar3 = this.paymentViewModel;
        if (cVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar3 = null;
        }
        if (!cVar3.b1()) {
            b bVar2 = this.onPaymentAddEditCreditNavigationListener;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            } else {
                bVar = bVar2;
            }
            bVar.G(card);
            return;
        }
        if (card.getDetails().f()) {
            com.disney.wdpro.payments.models.c details2 = card.getDetails();
            details2.g0(false);
            v30.c cVar4 = this.paymentViewModel;
            if (cVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar4 = null;
            }
            List list = (List) cVar4.I0().getValue();
            if (list != null && list.size() == 0) {
                z = true;
            }
            details2.e0(z);
            details2.j(true);
            details2.i(card.getIssuer());
            details2.J(card.getDisplayNumber());
            String strQ2 = card.getDetails().q();
            Intrinsics.checkNotNullExpressionValue(strQ2, "getExprDate(...)");
            details2.P(StringsKt.replace$default(t30.d.h(strQ2), "/", "", false, 4, (Object) null));
            details2.b0(t30.e.INSTANCE.q());
        }
        b bVar3 = this.onPaymentAddEditCreditNavigationListener;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
        } else {
            bVar = bVar3;
        }
        bVar.R(card);
    }

    private final void Y2(np.h hVar) {
        hVar.cardMergeErrorLabel.setText(t30.f0.f(this, "payment_wallet_merge_error"));
        hVar.addNewAddressText.setText(t30.f0.f(this, "payment_add_new_address"));
        hVar.creditSaveCardToProfile.setText(t30.f0.f(this, "payment_save_to_profile_compact"));
        hVar.creditSaveCardToProfileDisclaimer.setText(t30.f0.f(this, "payment_stored_card_disclaimer"));
        hVar.creditSaveCardToProfileHint.setText(t30.f0.f(this, "payment_save_card_info"));
        hVar.storedCardTandcError.setText(t30.f0.f(this, "payment_stored_card_error"));
        hVar.walletLimitPrompt.setText(t30.f0.f(this, "payment_wallet_limit_error"));
        hVar.creditSavePaymentCard.setText(t30.f0.f(this, "payment_continue_button"));
        hVar.removeCardButton.setText(t30.f0.f(this, "payment_remove_card_label"));
        hVar.walletDeletePrompt.setText(t30.f0.f(this, "payment_item_wallet_card_removable_warning_message"));
        hVar.creditCardNumberField.setLabel(t30.f0.f(this, "payment_card_num_label"));
        hVar.creditCardNumberField.setErrorMessage(t30.f0.f(this, "payment_credit_card_num_error"));
        hVar.expDateField.setLabel(t30.f0.f(this, "payment_exp_date_compact_label"));
        hVar.expDateField.setErrorMessage(t30.f0.f(this, "payment_exp_date_error"));
        hVar.creditSecurityCodeField.setLabel(t30.f0.f(this, "payment_cvv_compact_label"));
        hVar.creditSecurityCodeField.setErrorMessage(t30.f0.f(this, "payment_cvv_error"));
        hVar.cardHolderNameField.setLabel(t30.f0.f(this, "payment_cardholder_possessive_label"));
        hVar.cardHolderNameField.setErrorMessage(t30.f0.f(this, "payment_cardholder_error"));
        hVar.addNewAddressButton.setContentDescription(t30.f0.f(this, "payment_add_new_address_button"));
        hVar.addressSlideRightButton.setContentDescription(t30.f0.f(this, "payment_edit_address_button_content"));
    }

    private final void Z2(String pan) {
        np.h hVar = get_binding();
        if (hVar != null) {
            if (this.keyDel) {
                if (this.removingSpace) {
                    return;
                }
                if (StringsKt.endsWith$default(pan, " ", false, 2, (Object) null) || pan.length() == 5 || pan.length() == 10 || pan.length() == 15) {
                    String strSubstring = pan.substring(0, pan.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    hVar.creditCardNumberField.getEditText().setText(strSubstring);
                    hVar.creditCardNumberField.getEditText().setSelection(strSubstring.length());
                }
                this.removingSpace = true;
                this.keyDel = false;
                return;
            }
            if (!StringsKt.endsWith$default(pan, " ", false, 2, (Object) null) && (pan.length() == 4 || pan.length() == 9 || pan.length() == 14)) {
                String str = pan + " ";
                hVar.creditCardNumberField.getEditText().setText(str);
                hVar.creditCardNumberField.getEditText().setSelection(str.length());
                return;
            }
            if (StringsKt.endsWith$default(pan, " ", false, 2, (Object) null) || !(pan.length() == 5 || pan.length() == 10 || pan.length() == 15)) {
                if (pan.length() != 16 || StringsKt.contains$default(pan, " ", false, 2, (Object) null)) {
                    return;
                }
                String strD = t30.e.INSTANCE.d(pan);
                hVar.creditCardNumberField.getEditText().setText(strD);
                hVar.creditCardNumberField.getEditText().setSelection(strD.length());
                return;
            }
            String strSubstring2 = pan.substring(0, pan.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            String strSubstring3 = pan.substring(pan.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            String str2 = strSubstring2 + " " + strSubstring3;
            hVar.creditCardNumberField.getEditText().setText(str2);
            hVar.creditCardNumberField.getEditText().setSelection(str2.length());
        }
    }

    private final void a3() {
        t30.e eVar = t30.e.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        v30.c cVar = this.paymentViewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar = null;
        }
        Boolean boolValueOf = Boolean.valueOf(eVar.e(contextRequireContext, cVar));
        this.enableMicroBlink = boolValueOf;
        this.cameraVisibility = Intrinsics.areEqual(boolValueOf, Boolean.TRUE) ? 0 : 8;
    }

    private final void b3() {
        np.h hVar = get_binding();
        if (hVar != null) {
            if (hVar.expDateField.C()) {
                v30.a aVar = this.creditCardEntryViewModel;
                if (aVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    aVar = null;
                }
                if (!aVar.F()) {
                    hVar.expDateField.setErrorMessage(t30.f0.f(this, "payment_exp_date_error"));
                    hVar.expDateField.M(true);
                    return;
                }
            }
            if (hVar.expDateField.P()) {
                String text = hVar.expDateField.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                if (StringsKt.isBlank(text)) {
                    return;
                }
                hVar.expDateField.setErrorMessage(t30.f0.f(this, "payment_four_digit_year_error"));
                hVar.expDateField.u();
            }
        }
    }

    private final void c3(ShopDisneyFloatLabelTextField input) {
        boolean zB = input.B();
        input.setEmptyAllowed(true);
        input.r();
        input.u();
        input.setEmptyAllowed(zB);
        input.setHelperText(null);
    }

    private final void d3(String date) {
        np.h hVar = get_binding();
        if (hVar != null) {
            if (this.dateKeyDel || this.removingSlash) {
                if (this.removingSlash) {
                    return;
                }
                if (StringsKt.endsWith$default(date, "/", false, 2, (Object) null)) {
                    String strSubstring = date.substring(0, date.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    hVar.expDateField.getEditText().setText(strSubstring);
                    try {
                        hVar.expDateField.getEditText().setSelection(strSubstring.length());
                    } catch (IndexOutOfBoundsException unused) {
                        hVar.expDateField.getEditText().setSelection(hVar.expDateField.getEditText().getText().length());
                    }
                }
                this.removingSlash = true;
                this.dateKeyDel = false;
                return;
            }
            if (!StringsKt.endsWith$default(date, "/", false, 2, (Object) null) && date.length() == 2) {
                String str = date + "/";
                hVar.expDateField.getEditText().setText(str);
                hVar.expDateField.getEditText().setSelection(str.length());
                return;
            }
            if (StringsKt.endsWith$default(date, "/", false, 2, (Object) null) || date.length() != 3 || StringsKt.contains$default(date, "/", false, 2, (Object) null)) {
                if (date.length() != 6 || StringsKt.contains$default(date, "/", false, 2, (Object) null)) {
                    return;
                }
                String strB = t30.e.INSTANCE.b(date);
                hVar.expDateField.getEditText().setText(strB);
                hVar.expDateField.getEditText().setSelection(strB.length());
                return;
            }
            String strSubstring2 = date.substring(0, date.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            String strSubstring3 = date.substring(date.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            String str2 = strSubstring2 + "/" + strSubstring3;
            hVar.expDateField.getEditText().setText(str2);
            hVar.expDateField.getEditText().setSelection(str2.length());
        }
    }

    /* JADX INFO: renamed from: e3, reason: from getter */
    private final np.h get_binding() {
        return this._binding;
    }

    private final void g3() throws IOException {
        v30.a aVar = this.creditCardEntryViewModel;
        v30.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            aVar = null;
        }
        aVar.v0();
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("CARD_TO_EDIT_KEY") : null;
        DisplayCard displayCard = serializable instanceof DisplayCard ? (DisplayCard) serializable : null;
        v30.c cVar = this.paymentViewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar = null;
        }
        com.disney.wdpro.payments.models.n nVar = (com.disney.wdpro.payments.models.n) cVar.A0().getValue();
        if (nVar != null) {
            boolean z = true;
            if (displayCard != null) {
                v30.a aVar3 = this.creditCardEntryViewModel;
                if (aVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    aVar3 = null;
                }
                aVar3.z0(true);
                v30.a aVar4 = this.creditCardEntryViewModel;
                if (aVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    aVar4 = null;
                }
                com.disney.wdpro.payments.models.h hVarD = nVar.d();
                Intrinsics.checkNotNullExpressionValue(hVarD, "getUser(...)");
                aVar4.s0(hVarD, nVar.a(), displayCard);
            } else {
                v30.a aVar5 = this.creditCardEntryViewModel;
                if (aVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    aVar5 = null;
                }
                com.disney.wdpro.payments.models.h hVarD2 = nVar.d();
                Intrinsics.checkNotNullExpressionValue(hVarD2, "getUser(...)");
                aVar5.r0(hVarD2, nVar.a());
            }
            v30.a aVar6 = this.creditCardEntryViewModel;
            if (aVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar6 = null;
            }
            t30.e eVar = t30.e.INSTANCE;
            if (!eVar.x().t() && !eVar.x().u()) {
                z = false;
            }
            aVar6.A0(z);
            v30.a aVar7 = this.creditCardEntryViewModel;
            if (aVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            } else {
                aVar2 = aVar7;
            }
            aVar2.B0(eVar.x().c());
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00ca  */
    private final void h3() {
        int i2;
        int i3;
        String strC;
        String strA;
        final np.h hVar = get_binding();
        if (hVar != null) {
            t30.e eVar = t30.e.INSTANCE;
            v30.a aVar = null;
            if (eVar.L()) {
                TextView textView = hVar.cardMergeErrorLabel;
                eVar.p();
                textView.setText((CharSequence) null);
                hVar.cardMergeErrorLabel.setVisibility(0);
            }
            v30.a aVar2 = this.creditCardEntryViewModel;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar2 = null;
            }
            String strA0 = aVar2.a0();
            if (strA0 != null) {
                hVar.creditSecurityCodeField.getValidators().clear();
                hVar.creditSecurityCodeField.setText(strA0);
            }
            v30.a aVar3 = this.creditCardEntryViewModel;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar3 = null;
            }
            String strK = aVar3.K();
            if (strK != null) {
                hVar.cardHolderNameField.setText(strK);
            }
            v30.a aVar4 = this.creditCardEntryViewModel;
            if (aVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar4 = null;
            }
            aVar4.c0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.q1
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.d.p3(this.a, (com.disney.wdpro.payments.models.a) obj);
                }
            });
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = hVar.creditCardNumberField;
            if (shopDisneyContentAwareTextField != null) {
                shopDisneyContentAwareTextField.i(new View.OnFocusChangeListener() { // from class: p30.r2
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view, boolean z) {
                        com.disney.wdpro.paymentsui.fragments.d.q3(hVar, this, view, z);
                    }
                });
            }
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField2 = hVar.creditSecurityCodeField;
            v30.a aVar5 = this.creditCardEntryViewModel;
            if (aVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar5 = null;
            }
            if (aVar5.getShowSecurityCode()) {
                i2 = 0;
            } else {
                v30.a aVar6 = this.creditCardEntryViewModel;
                if (aVar6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    aVar6 = null;
                }
                aVar6.G();
                i2 = 8;
            }
            shopDisneyContentAwareTextField2.setVisibility(i2);
            hVar.creditSecurityCodeField.i(new View.OnFocusChangeListener() { // from class: p30.s2
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.d.r3(this.a, hVar, view, z);
                }
            });
            LinearLayout linearLayout = hVar.creditCardSaveToProfileLayout;
            v30.a aVar7 = this.creditCardEntryViewModel;
            if (aVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar7 = null;
            }
            if (aVar7.getShowSaveCardOption()) {
                v30.a aVar8 = this.creditCardEntryViewModel;
                if (aVar8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    aVar8 = null;
                }
                if (aVar8.getEditMode() && eVar.x().u()) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
            } else {
                i3 = 8;
            }
            linearLayout.setVisibility(i3);
            hVar.storedCardTandC.setText(t30.f0.f(this, "payment_stored_card_disclaimer"));
            eVar.p();
            CharSequence charSequenceFromHtml = "";
            TextView textView2 = hVar.creditSaveCardToProfileHint;
            v30.a aVar9 = this.creditCardEntryViewModel;
            if (aVar9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar9 = null;
            }
            if (aVar9.getEditMode()) {
                strC = "";
            } else {
                strC = eVar.C();
                if (strC == null) {
                    strC = t30.f0.f(this, "payment_save_card_info");
                }
            }
            textView2.setText(strC);
            TextView textView3 = hVar.creditSaveCardToProfileDisclaimer;
            v30.a aVar10 = this.creditCardEntryViewModel;
            if (aVar10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar10 = null;
            }
            if (aVar10.getEditMode() || (strA = eVar.A()) == null) {
                strA = "";
            }
            textView3.setText(strA);
            String strD = eVar.D();
            if (strD != null) {
                TextView textView4 = hVar.creditSaveCardToProfileTnC;
                v30.a aVar11 = this.creditCardEntryViewModel;
                if (aVar11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    aVar11 = null;
                }
                if (!aVar11.getEditMode() || !eVar.x().u()) {
                    charSequenceFromHtml = hVar.creditSaveCardToProfile.getVisibility() == 0 ? Html.fromHtml(strD, 0) : Html.fromHtml(strD, 0);
                }
                textView4.setText(charSequenceFromHtml);
                textView4.setMovementMethod(LinkMovementMethod.getInstance());
                textView4.setVisibility(hVar.creditSaveCardToProfile.getVisibility());
            }
            CheckBox checkBox = hVar.creditSaveCardToProfile;
            v30.a aVar12 = this.creditCardEntryViewModel;
            if (aVar12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar12 = null;
            }
            checkBox.setChecked(aVar12.o0());
            hVar.creditSaveCardToProfile.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: p30.u2
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.d.u3(this.a, compoundButton, z);
                }
            });
            v30.c cVar = this.paymentViewModel;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar = null;
            }
            if (t30.d.d(cVar) && eVar.x().u()) {
                LinearLayout linearLayout2 = hVar.creditCardSaveToProfileLayout;
                Intrinsics.checkNotNullExpressionValue(linearLayout2, "creditCardSaveToProfileLayout");
                t30.u.e(linearLayout2, false, false, 2, null);
                hVar.walletLimitPrompt.setVisibility(0);
                hVar.creditSaveCardToProfileDisclaimer.setVisibility(8);
            } else {
                LinearLayout linearLayout3 = hVar.creditCardSaveToProfileLayout;
                Intrinsics.checkNotNullExpressionValue(linearLayout3, "creditCardSaveToProfileLayout");
                t30.u.e(linearLayout3, true, false, 2, null);
                hVar.walletLimitPrompt.setVisibility(8);
            }
            EditText editText = hVar.cardHolderNameField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText, "getEditText(...)");
            w.a(editText, new Function1() { // from class: p30.v2
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.d.v3(this.a, (String) obj);
                }
            });
            EditText editText2 = hVar.creditSecurityCodeField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText2, "getEditText(...)");
            w.a(editText2, new Function1() { // from class: p30.r1
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.d.w3(this.a, (String) obj);
                }
            });
            hVar.creditCardNumberField.getEditText().setOnKeyListener(new View.OnKeyListener() { // from class: p30.s1
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i4, KeyEvent keyEvent) {
                    return com.disney.wdpro.paymentsui.fragments.d.i3(this.a, view, i4, keyEvent);
                }
            });
            EditText editText3 = hVar.creditCardNumberField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText3, "getEditText(...)");
            w.a(editText3, new Function1() { // from class: p30.t1
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.d.j3(this.a, (String) obj);
                }
            });
            hVar.expDateField.getEditText().setOnKeyListener(new View.OnKeyListener() { // from class: p30.u1
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i4, KeyEvent keyEvent) {
                    return com.disney.wdpro.paymentsui.fragments.d.k3(this.a, view, i4, keyEvent);
                }
            });
            EditText editText4 = hVar.expDateField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText4, "getEditText(...)");
            w.a(editText4, new Function1() { // from class: p30.b2
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.d.l3(this.a, hVar, (String) obj);
                }
            });
            hVar.expDateField.i(new View.OnFocusChangeListener() { // from class: p30.m2
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.d.m3(hVar, this, view, z);
                }
            });
            hVar.creditCardNumberField.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: p30.p2
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView5, int i4, KeyEvent keyEvent) {
                    return com.disney.wdpro.paymentsui.fragments.d.n3(hVar, textView5, i4, keyEvent);
                }
            });
            hVar.expDateField.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: p30.q2
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView5, int i4, KeyEvent keyEvent) {
                    return com.disney.wdpro.paymentsui.fragments.d.o3(hVar, textView5, i4, keyEvent);
                }
            });
            v30.a aVar13 = this.creditCardEntryViewModel;
            if (aVar13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            } else {
                aVar = aVar13;
            }
            String strS = aVar.S();
            if (strS != null) {
                hVar.expDateField.setText(eVar.c(strS));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i3(d dVar, View view, int i2, KeyEvent keyEvent) {
        dVar.keyDel = i2 == 67;
        dVar.removingSpace = false;
        return false;
    }

    private final void inject() {
        b parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (!(parentFragment instanceof b)) {
                throw new RuntimeException("Parent fragment must implement " + b.class.getSimpleName());
            }
        } else {
            if (!(requireActivity() instanceof b)) {
                throw new RuntimeException(getContext() + " must implement " + b.class.getSimpleName());
            }
            b bVarRequireActivity = requireActivity();
            if (bVarRequireActivity == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener");
            }
            parentFragment = bVarRequireActivity;
        }
        this.onPaymentAddEditCreditNavigationListener = parentFragment;
        this.creditCardEntryViewModel = (v30.a) v1.d(requireActivity(), getViewModelFactory()).a(v30.a.class);
        f3();
        this.paymentViewModel = (v30.c) v1.d(requireActivity(), (u1.c) null).a(v30.c.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j3(d dVar, String str) {
        Intrinsics.checkNotNullParameter(str, "pan");
        dVar.Z2(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k3(d dVar, View view, int i2, KeyEvent keyEvent) {
        dVar.dateKeyDel = i2 == 67;
        dVar.removingSlash = false;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l3(d dVar, np.h hVar, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        dVar.d3(str);
        String text = hVar.expDateField.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        List listSplit$default = StringsKt.split$default(text, new String[]{"/"}, false, 0, 6, (Object) null);
        v30.a aVar = null;
        if (listSplit$default.size() > 1) {
            v30.a aVar2 = dVar.creditCardEntryViewModel;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar2 = null;
            }
            aVar2.G0((String) listSplit$default.get(0), (String) listSplit$default.get(1), true);
            dVar.b3();
        } else {
            v30.a aVar3 = dVar.creditCardEntryViewModel;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar3 = null;
            }
            aVar3.G0((String) listSplit$default.get(0), "", true);
        }
        v30.a aVar4 = dVar.creditCardEntryViewModel;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
        } else {
            aVar = aVar4;
        }
        aVar.G();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m3(np.h hVar, d dVar, View view, boolean z) {
        b bVar = null;
        v30.a aVar = null;
        if (z) {
            ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField = hVar.expDateField;
            Intrinsics.checkNotNullExpressionValue(shopDisneyFloatLabelTextField, "expDateField");
            dVar.c3(shopDisneyFloatLabelTextField);
            b bVar2 = dVar.onPaymentAddEditCreditNavigationListener;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            } else {
                bVar = bVar2;
            }
            bVar.P0((int) view.getY());
            return;
        }
        String text = hVar.expDateField.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        List listSplit$default = StringsKt.split$default(text, new String[]{"/"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() <= 1) {
            hVar.expDateField.setHelperText(t30.f0.f(dVar, "payment_exp_date_error"));
            hVar.expDateField.M(true);
            return;
        }
        v30.a aVar2 = dVar.creditCardEntryViewModel;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
        } else {
            aVar = aVar2;
        }
        aVar.G0((String) listSplit$default.get(0), (String) listSplit$default.get(1), true);
        if (hVar.expDateField.C()) {
            return;
        }
        hVar.expDateField.setHelperText(t30.f0.f(dVar, "payment_exp_date_error"));
        hVar.expDateField.M(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n3(np.h hVar, TextView textView, int i2, KeyEvent keyEvent) {
        if (i2 != 5) {
            return false;
        }
        hVar.expDateField.getEditText().requestFocus();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o3(np.h hVar, TextView textView, int i2, KeyEvent keyEvent) {
        if (i2 != 5) {
            return false;
        }
        hVar.creditSecurityCodeField.getEditText().requestFocus();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p3(d dVar, com.disney.wdpro.payments.models.a aVar) {
        Intrinsics.checkNotNull(aVar);
        dVar.Q3(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q3(np.h hVar, d dVar, View view, boolean z) {
        b bVar = null;
        if (!z) {
            String text = hVar.creditCardNumberField.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            String strReplace = new Regex("\\s").replace(text, "");
            v30.a aVar = dVar.creditCardEntryViewModel;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar = null;
            }
            v30.a.j0(aVar, strReplace, null, 2, null);
            return;
        }
        v80.s.i(hVar.creditCardNumberField.getEditText());
        hVar.creditCardNumberField.p();
        b bVar2 = dVar.onPaymentAddEditCreditNavigationListener;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
        } else {
            bVar = bVar2;
        }
        bVar.P0((int) view.getY());
        hVar.creditSecurityCodeField.p();
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = hVar.creditSecurityCodeField;
        Intrinsics.checkNotNullExpressionValue(shopDisneyContentAwareTextField, "creditSecurityCodeField");
        dVar.c3(shopDisneyContentAwareTextField);
        hVar.cardIssuerImage.setVisibility(8);
        hVar.scanCardImage.setVisibility(dVar.cameraVisibility);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r3(d dVar, np.h hVar, View view, boolean z) {
        if (!z) {
            hVar.creditSecurityCodeField.getEditText().setTransformationMethod(new PasswordTransformationMethod());
            return;
        }
        b bVar = dVar.onPaymentAddEditCreditNavigationListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            bVar = null;
        }
        bVar.P0((int) view.getY());
        hVar.creditSecurityCodeField.getEditText().setTransformationMethod(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x006f  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c8  */
    public static final Unit s3(d dVar, np.h hVar) {
        String strD;
        String strTakeLast;
        v30.a aVar = dVar.creditCardEntryViewModel;
        v30.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            aVar = null;
        }
        if (aVar.T().getValue() == null) {
            hVar.storedCardTandcError.setVisibility(0);
        } else {
            v30.a aVar3 = dVar.creditCardEntryViewModel;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar3 = null;
            }
            if (aVar3.R().getValue() == null) {
                hVar.storedCardTandcError.setVisibility(0);
            } else {
                androidx.fragment.app.r rVarRequireActivity = dVar.requireActivity();
                Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
                v30.a aVar4 = dVar.creditCardEntryViewModel;
                if (aVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    aVar4 = null;
                }
                g30.b bVar = (g30.b) aVar4.T().getValue();
                v30.a aVar5 = dVar.creditCardEntryViewModel;
                if (aVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    aVar5 = null;
                }
                String strM = t30.d.m(bVar, (Boolean) aVar5.m0().getValue());
                if (strM != null) {
                    Context contextRequireContext = dVar.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    strD = t30.f0.d(contextRequireContext, strM);
                    if (strD == null) {
                        strD = "";
                    }
                } else {
                    strD = "";
                }
                t30.p pVar = new t30.p(rVarRequireActivity);
                t30.e eVar = t30.e.INSTANCE;
                eVar.p();
                String strReplaceFirst = StringsKt.replaceFirst("", "{{arg}}", strD, true);
                v30.a aVar6 = dVar.creditCardEntryViewModel;
                if (aVar6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                } else {
                    aVar2 = aVar6;
                }
                String str = (String) aVar2.R().getValue();
                if (str == null || (strTakeLast = StringsKt.takeLast(str, 4)) == null) {
                    strTakeLast = "";
                }
                String strReplaceFirst2 = StringsKt.replaceFirst(strReplaceFirst, "{{arg}}", strTakeLast, true);
                eVar.p();
                pVar.p("");
                pVar.n(strReplaceFirst2);
                pVar.m("");
                pVar.o(t30.f0.d(rVarRequireActivity, "payment_delete_alert_ok_btn"));
                pVar.l(new Function0() { // from class: p30.o2
                    public final Object invoke() {
                        return com.disney.wdpro.paymentsui.fragments.d.t3();
                    }
                });
                pVar.e(false);
                pVar.q();
                dVar.navigationWarning = pVar;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t3() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u3(d dVar, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        v30.a aVar = dVar.creditCardEntryViewModel;
        b bVar = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            aVar = null;
        }
        aVar.I(z);
        if (z) {
            b bVar2 = dVar.onPaymentAddEditCreditNavigationListener;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            } else {
                bVar = bVar2;
            }
            bVar.a(n30.c.saveToProfileSelected, MapsKt.emptyMap());
            return;
        }
        b bVar3 = dVar.onPaymentAddEditCreditNavigationListener;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
        } else {
            bVar = bVar3;
        }
        bVar.a(n30.c.saveToProfileDeselected, MapsKt.emptyMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v3(d dVar, String str) {
        Intrinsics.checkNotNullParameter(str, "cardHolderName");
        v30.a aVar = dVar.creditCardEntryViewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            aVar = null;
        }
        aVar.E0(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w3(d dVar, String str) {
        Intrinsics.checkNotNullParameter(str, "securityCode");
        v30.a aVar = dVar.creditCardEntryViewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            aVar = null;
        }
        aVar.J0(str);
        return Unit.INSTANCE;
    }

    private final void x3() {
        v30.a aVar = this.creditCardEntryViewModel;
        b bVar = null;
        v30.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            aVar = null;
        }
        if (aVar.getIsUserLoggedIn()) {
            v30.a aVar3 = this.creditCardEntryViewModel;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar3 = null;
            }
            if (aVar3.getCardOnFile()) {
                v30.c cVar = this.paymentViewModel;
                if (cVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    cVar = null;
                }
                v30.a aVar4 = this.creditCardEntryViewModel;
                if (aVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                } else {
                    aVar2 = aVar4;
                }
                String strO = aVar2.U().o();
                Intrinsics.checkNotNullExpressionValue(strO, "getCardToken(...)");
                cVar.f1(strO);
                return;
            }
        }
        v30.a aVar5 = this.creditCardEntryViewModel;
        if (aVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            aVar5 = null;
        }
        aVar5.v0();
        v30.c cVar2 = this.paymentViewModel;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar2 = null;
        }
        cVar2.j1();
        b bVar2 = this.onPaymentAddEditCreditNavigationListener;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
        } else {
            bVar = bVar2;
        }
        bVar.navigateBack();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0108  */
    /* JADX WARN: Code duplicated, block: B:35:0x010c  */
    /* JADX WARN: Code duplicated, block: B:38:0x011e  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void y3() {
        v30.a aVar;
        final np.h hVar = get_binding();
        if (hVar != null) {
            Y2(hVar);
            t30.e eVar = t30.e.INSTANCE;
            eVar.p();
            v30.c cVar = this.paymentViewModel;
            b bVar = null;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar = null;
            }
            cVar.T0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.v1
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.d.z3(hVar, this, (Boolean) obj);
                }
            });
            v30.c cVar2 = this.paymentViewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar2 = null;
            }
            cVar2.o0().observe(getViewLifecycleOwner(), new z(new Function1() { // from class: p30.e2
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.d.I3(this.a, (Unit) obj);
                }
            }));
            v30.c cVar3 = this.paymentViewModel;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar3 = null;
            }
            cVar3.n0().observe(getViewLifecycleOwner(), new z(new Function1() { // from class: p30.f2
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.d.J3(this.a, (Throwable) obj);
                }
            }));
            v30.c cVar4 = this.paymentViewModel;
            if (cVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar4 = null;
            }
            cVar4.m0().observe(getViewLifecycleOwner(), new z(new Function1() { // from class: p30.g2
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.d.K3(this.a, (Unit) obj);
                }
            }));
            if (this.inLineView) {
                v30.a aVar2 = this.creditCardEntryViewModel;
                if (aVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    aVar2 = null;
                }
                aVar2.L().observe(getViewLifecycleOwner(), new s0() { // from class: p30.h2
                    public final void onChanged(Object obj) {
                        com.disney.wdpro.paymentsui.fragments.d.L3(this.a, (DisplayCard) obj);
                    }
                });
            }
            final Function1 function1 = new Function1() { // from class: p30.i2
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.d.M3(this.a, (View) obj);
                }
            };
            hVar.addNewAddressButton.setOnClickListener(new View.OnClickListener() { // from class: p30.j2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.d.N3(function1, view);
                }
            });
            hVar.addBillingAddressLayout.setOnClickListener(new View.OnClickListener() { // from class: p30.k2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.d.O3(function1, view);
                }
            });
            hVar.addressSlideRightButton.setOnClickListener(new View.OnClickListener() { // from class: p30.l2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.d.P3(function1, view);
                }
            });
            hVar.creditSavePaymentCard.setOnClickListener(new View.OnClickListener() { // from class: p30.n2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.d.A3(this.a, view);
                }
            });
            v30.a aVar3 = this.creditCardEntryViewModel;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar3 = null;
            }
            if (aVar3.getEditMode()) {
                v30.a aVar4 = this.creditCardEntryViewModel;
                if (aVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    aVar4 = null;
                }
                if (aVar4.U().v().booleanValue()) {
                    hVar.creditCardNumberField.setFocusable(false);
                    hVar.creditCardNumberField.setEnabled(false);
                    TextView textView = hVar.removeCardButton;
                    textView.setOnClickListener(new View.OnClickListener() { // from class: p30.w1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            com.disney.wdpro.paymentsui.fragments.d.B3(this.a, view);
                        }
                    });
                    textView.setVisibility(0);
                } else {
                    aVar = this.creditCardEntryViewModel;
                    if (aVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                        aVar = null;
                    }
                    if (!aVar.U().v().booleanValue()) {
                        eVar.p();
                        hVar.walletDeletePrompt.setVisibility(0);
                    }
                }
            } else {
                aVar = this.creditCardEntryViewModel;
                if (aVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    aVar = null;
                }
                if (!aVar.U().v().booleanValue()) {
                    eVar.p();
                    hVar.walletDeletePrompt.setVisibility(0);
                }
            }
            hVar.addCreditCardInputLayout.setOnClickListener(new View.OnClickListener() { // from class: p30.x1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.d.C3(hVar, view);
                }
            });
            List<com.disney.wdpro.support.input.validation.e> validators = hVar.creditCardNumberField.getValidators();
            v30.a aVar5 = this.creditCardEntryViewModel;
            if (aVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar5 = null;
            }
            validators.add(aVar5.getCreditCardValidator());
            hVar.creditCardNumberField.h(new InputFilter.LengthFilter(19));
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams.topMargin = 5;
            hVar.creditCardNumberField.getEditText().setLayoutParams(layoutParams);
            hVar.creditCardNumberField.getEditText().setTextSize(14.0f);
            hVar.expDateField.getEditText().setTextSize(16.0f);
            hVar.creditSecurityCodeField.getEditText().setImeOptions(6);
            hVar.creditSecurityCodeField.getEditText().setTextSize(14.0f);
            hVar.cardHolderNameField.getEditText().setTextSize(14.0f);
            hVar.cardHolderNameField.getEditText().setImeOptions(6);
            hVar.cardHolderNameField.h(this.nameFilter);
            hVar.cardHolderNameField.h(new InputFilter.LengthFilter(eVar.z()));
            ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField = hVar.cardHolderNameField;
            String strW = eVar.w("cardholderName", "minlength");
            if (strW == null) {
                strW = t30.f0.f(this, "payment_cardholder_error");
            }
            shopDisneyFloatLabelTextField.j(new e(strW));
            ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField2 = hVar.cardHolderNameField;
            String strW2 = eVar.w("cardholderName", "maxlength");
            if (strW2 == null) {
                strW2 = t30.f0.f(this, "payment_cardholder_error");
            }
            shopDisneyFloatLabelTextField2.j(new f(strW2));
            ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField3 = hVar.cardHolderNameField;
            String strW3 = eVar.w("cardholderName", "pattern");
            if (strW3 == null) {
                strW3 = t30.f0.f(this, "payment_cardholder_error");
            }
            shopDisneyFloatLabelTextField3.j(new g(strW3));
            ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField4 = hVar.cardHolderNameField;
            String strW4 = eVar.w("cardholderName", "required");
            if (strW4 == null) {
                strW4 = t30.f0.f(this, "payment_cardholder_error");
            }
            shopDisneyFloatLabelTextField4.j(new h(strW4));
            hVar.creditSecurityCodeField.getEditText().setTypeface(Typeface.DEFAULT);
            hVar.creditSecurityCodeField.getEditText().setTransformationMethod(new PasswordTransformationMethod());
            hVar.creditSecurityCodeField.getEditText().setInputType(2);
            hVar.creditSecurityCodeField.getEditText().setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(4)});
            List<com.disney.wdpro.support.input.validation.e> validators2 = hVar.creditSecurityCodeField.getValidators();
            v30.a aVar6 = this.creditCardEntryViewModel;
            if (aVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar6 = null;
            }
            validators2.add(aVar6.getSecurityCodeValidator());
            hVar.expDateField.getEditText().setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(7)});
            hVar.expDateField.j(new i(t30.f0.f(this, "payment_exp_month_error")));
            hVar.expDateField.j(new j(t30.f0.f(this, "payment_four_digit_year_error")));
            v30.a aVar7 = this.creditCardEntryViewModel;
            if (aVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar7 = null;
            }
            aVar7.h0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.y1
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.d.D3(hVar, this, (Throwable) obj);
                }
            });
            v30.a aVar8 = this.creditCardEntryViewModel;
            if (aVar8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar8 = null;
            }
            aVar8.R().observe(getViewLifecycleOwner(), new s0() { // from class: p30.z1
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.d.E3(hVar, this, (String) obj);
                }
            });
            v30.a aVar9 = this.creditCardEntryViewModel;
            if (aVar9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar9 = null;
            }
            aVar9.T().observe(getViewLifecycleOwner(), new s0() { // from class: p30.a2
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.d.F3(hVar, this, (g30.b) obj);
                }
            });
            v30.a aVar10 = this.creditCardEntryViewModel;
            if (aVar10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar10 = null;
            }
            aVar10.Z().observe(getViewLifecycleOwner(), new s0() { // from class: p30.c2
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.d.G3(hVar, (Boolean) obj);
                }
            });
            ImageView imageView = hVar.scanCardImage;
            a3();
            imageView.setVisibility(this.cameraVisibility);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: p30.d2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.d.H3(this.a, view);
                }
            });
            Bundle arguments = getArguments();
            String string = arguments != null ? arguments.getString("CUSTOM_TITLE_KEY") : null;
            if (string == null || string.length() == 0) {
                v30.a aVar11 = this.creditCardEntryViewModel;
                if (aVar11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    aVar11 = null;
                }
                string = aVar11.getEditMode() ? t30.f0.f(this, "payment_edit_credit_card_title") : t30.f0.f(this, "payment_add_a_credit_card_title");
            }
            b bVar2 = this.onPaymentAddEditCreditNavigationListener;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            } else {
                bVar = bVar2;
            }
            bVar.b(string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z3(np.h hVar, d dVar, Boolean bool) {
        hVar.creditSavePaymentCard.setEnabled(!bool.booleanValue());
        b bVar = dVar.onPaymentAddEditCreditNavigationListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            bVar = null;
        }
        Intrinsics.checkNotNull(bool);
        bVar.i(bool.booleanValue());
    }

    public final v30.d f3() {
        Intrinsics.throwUninitializedPropertyAccessException("payViewModelFactory");
        return null;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onActivityCreated(Bundle savedInstanceState) throws IOException {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        inject();
        this.inLineView = true;
        if (!this.initialized) {
            this.initialized = true;
            g3();
        }
        y3();
        h3();
        v30.a aVar = this.creditCardEntryViewModel;
        b bVar = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            aVar = null;
        }
        if (aVar.getEditMode()) {
            b bVar2 = this.onPaymentAddEditCreditNavigationListener;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                bVar2 = null;
            }
            bVar2.a(n30.c.checkoutpayment_editcard, MapsKt.emptyMap());
        } else {
            b bVar3 = this.onPaymentAddEditCreditNavigationListener;
            if (bVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                bVar3 = null;
            }
            bVar3.a(n30.c.checkoutpayment_addcard, MapsKt.emptyMap());
        }
        if (t30.e.INSTANCE.G()) {
            b bVar4 = this.onPaymentAddEditCreditNavigationListener;
            if (bVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            } else {
                bVar = bVar4;
            }
            bVar.q();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws IOException {
        String strValueOf;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField;
        EditText editText;
        com.disney.wdpro.payments.models.n nVar;
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 303 && resultCode == -1 && data != null) {
            BaseIntentTransferable baseIntentTransferable = this.mRecognizerBundle;
            v30.c cVar = null;
            v30.a aVar = null;
            if (baseIntentTransferable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecognizerBundle");
                baseIntentTransferable = null;
            }
            baseIntentTransferable.g(data);
            Entity entity = this.mRecognizer;
            if (entity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecognizer");
                entity = null;
            }
            BlinkCardRecognizer.Result resultD = entity.d();
            Intrinsics.checkNotNullExpressionValue(resultD, "getResult(...)");
            BlinkCardRecognizer.Result result = resultD;
            if (result.i() != Recognizer.Result.a.Valid) {
                v30.c cVar2 = this.paymentViewModel;
                if (cVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                } else {
                    cVar = cVar2;
                }
                t30.e.INSTANCE.b0(cVar, result.i().name());
                LogInstrumentation.e("microBlink-result", "Invalid Results: " + result);
                return;
            }
            t30.e eVar = t30.e.INSTANCE;
            v30.c cVar3 = this.paymentViewModel;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar3 = null;
            }
            eVar.c0(cVar3, result);
            String strB = result.n().b();
            Intrinsics.checkNotNullExpressionValue(strB, "getOriginalDateString(...)");
            String strC = eVar.c(strB);
            boolean zW0 = eVar.w0(strC);
            String strP = result.p();
            if (strP == null || strP.length() == 0) {
                np.h hVar = get_binding();
                strValueOf = String.valueOf((hVar == null || (shopDisneyFloatLabelTextField = hVar.cardHolderNameField) == null || (editText = shopDisneyFloatLabelTextField.getEditText()) == null) ? null : editText.getText());
            } else {
                strValueOf = result.p();
            }
            Intrinsics.checkNotNull(strValueOf);
            com.disney.wdpro.payments.models.c.a aVarH = new com.disney.wdpro.payments.models.c.a().h(strValueOf);
            if (!zW0) {
                strC = "";
            }
            com.disney.wdpro.payments.models.c.a aVarL = aVarH.i(strC).s(result.m()).v(g30.a.CREDIT_CARD).l(true);
            v30.c cVar4 = this.paymentViewModel;
            if (cVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar4 = null;
            }
            androidx.lifecycle.r0<com.disney.wdpro.payments.models.n> r0VarA0 = cVar4.A0();
            if (r0VarA0 == null || (nVar = (com.disney.wdpro.payments.models.n) r0VarA0.getValue()) == null) {
                return;
            }
            v30.a aVar2 = this.creditCardEntryViewModel;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            } else {
                aVar = aVar2;
            }
            com.disney.wdpro.payments.models.h hVarD = nVar.d();
            Intrinsics.checkNotNullExpressionValue(hVarD, "getUser(...)");
            com.disney.wdpro.payments.models.e eVarA = nVar.a();
            String strL = result.l();
            Intrinsics.checkNotNullExpressionValue(strL, "getCardNumber(...)");
            String strReplace$default = StringsKt.replace$default(strL, " ", "", false, 4, (Object) null);
            com.disney.wdpro.payments.models.c cVarA = aVarL.a();
            Intrinsics.checkNotNullExpressionValue(cVarA, "build(...)");
            aVar.s0(hVarD, eVarA, new DisplayCard(strReplace$default, null, cVarA, false, false, false, null, null, 0.0d, 0.0d, 0L, null, false, false, false, false, 0.0d, false, false, false, false, 2097136, null));
            h3();
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LogInstrumentation.d("AddEditCCFrag", d.class.getName());
        this._binding = np.h.c(inflater, container, false);
        np.h hVar = get_binding();
        if (hVar != null) {
            return hVar.b();
        }
        return null;
    }

    public void onDestroy() {
        t30.e.INSTANCE.l0(false);
        super/*androidx.fragment.app.Fragment*/.onDestroy();
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public void onResume() {
        super.onResume();
        h3();
    }
}
