package com.disney.hkdlfulfillment.view.order.detail;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.activity.o0;
import androidx.activity.t0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.lifecycle.e0;
import androidx.navigation.z;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.analytics.AnalyticsTracker;
import com.disney.hkdlcore.domain.entity.MaintenanceDomain;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.views.bases.HKDLBaseFragment;
import com.disney.hkdlfulfillment.view.order.detail.PaymentSuccessFragment;
import com.disney.wdpro.support.views.HyperionButton;
import gl.g;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import tl.l;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u001b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d¨\u0006!"}, d2 = {"Lcom/disney/hkdlfulfillment/view/order/detail/PaymentSuccessFragment;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;", "Lgl/g;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "w2", "()Ljava/lang/Void;", C4Constants.LogDomain.DEFAULT, "maintenanceTitle", "()Ljava/lang/String;", "Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", "maintenanceDomainIfRequired", "()Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", "Landroid/view/LayoutInflater;", "layoutInflater", "v2", "(Landroid/view/LayoutInflater;)Lgl/g;", C4Constants.LogDomain.DEFAULT, "y2", "(Lgl/g;)V", "Ltl/l;", "a", "Landroidx/navigation/z;", "x2", "()Ltl/l;", "args", C4Constants.LogDomain.DEFAULT, "b", "J", "lastClickTime", "c", "debounceInterval", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nPaymentSuccessFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentSuccessFragment.kt\ncom/disney/hkdlfulfillment/view/order/detail/PaymentSuccessFragment\n+ 2 FragmentNavArgsLazy.kt\nandroidx/navigation/fragment/FragmentNavArgsLazyKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,80:1\n42#2,3:81\n29#3:84\n*S KotlinDebug\n*F\n+ 1 PaymentSuccessFragment.kt\ncom/disney/hkdlfulfillment/view/order/detail/PaymentSuccessFragment\n*L\n21#1:81,3\n67#1:84\n*E\n"})
public final class PaymentSuccessFragment extends HKDLBaseFragment<g> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private long lastClickTime;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final z args = new z(Reflection.getOrCreateKotlinClass(l.class), new b(this));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long debounceInterval = 1000;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/hkdlfulfillment/view/order/detail/PaymentSuccessFragment$a", "Landroidx/activity/o0;", C4Constants.LogDomain.DEFAULT, "handleOnBackPressed", "()V", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a extends o0 {
        a() {
            super(true);
        }

        public void handleOnBackPressed() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nFragmentNavArgsLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentNavArgsLazy.kt\nandroidx/navigation/fragment/FragmentNavArgsLazyKt$navArgs$1\n*L\n1#1,43:1\n*E\n"})
    public static final class b implements Function0<Bundle> {
        final /* synthetic */ Fragment a;

        public b(Fragment fragment) {
            this.a = fragment;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle arguments = this.a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.a + " has null arguments");
        }
    }

    private final l x2() {
        return (l) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z2(PaymentSuccessFragment paymentSuccessFragment, g gVar, View view) {
        Object obj;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - paymentSuccessFragment.lastClickTime >= paymentSuccessFragment.debounceInterval) {
            paymentSuccessFragment.lastClickTime = jCurrentTimeMillis;
            try {
                Result.Companion companion = Result.Companion;
                String strB = paymentSuccessFragment.x2().b();
                Intrinsics.checkNotNullExpressionValue(strB, "getTransactionId(...)");
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("hkdl://fulfillment/myexperience?transactionId=" + strB + "&entryPoint=payment-success"));
                paymentSuccessFragment.startActivity(intent);
                paymentSuccessFragment.requireActivity().finish();
                po.b application = paymentSuccessFragment.requireActivity().getApplication();
                Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
                new AnalyticsTracker(application.s().c()).trackAction(null, "PaymentSuccessContinue");
                obj = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Result.exceptionOrNull-impl(obj);
        }
    }

    public /* bridge */ /* synthetic */ String getAnalyticsPageName() {
        return (String) w2();
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment, com.disney.hkdlcore.views.maintenance.IMaintenance
    public MaintenanceDomain maintenanceDomainIfRequired() {
        return MaintenanceDomain.FULFILLMENT;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment, com.disney.hkdlcore.views.maintenance.IMaintenance
    public String maintenanceTitle() {
        return super.maintenanceTitle();
    }

    @Override // com.disney.hkdlcore.views.interfaces.ViewBindingOwner
    /* JADX INFO: renamed from: v2, reason: merged with bridge method [inline-methods] */
    public g createViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        g gVarC = g.c(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(gVarC, "inflate(...)");
        return gVarC;
    }

    public Void w2() {
        return null;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    /* JADX INFO: renamed from: y2, reason: merged with bridge method [inline-methods] */
    public void onViewCreated(final g gVar) {
        t0 onBackPressedDispatcher;
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        a aVar = new a();
        r activity = getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            e0 viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            onBackPressedDispatcher.g(viewLifecycleOwner, aVar);
        }
        getBinding().e.setContentDescription(bl.a.ORDER_HISTORY_IMAGE_PAYMENT_SUCCESS.getValue());
        String strA = x2().a();
        Intrinsics.checkNotNullExpressionValue(strA, "getDisplayAmount(...)");
        getBinding().b.setText(strA);
        getBinding().b.setContentDescription(bl.a.ORDER_HISTORY_TEXT_PAYMENT_SUCCESS_AMOUNT.getValue());
        TextView textView = getBinding().f;
        Context context = getContext();
        textView.setText(context != null ? ViewKt.localize(context, "store_payment.title.pay_success.text") : null);
        getBinding().f.setContentDescription(bl.a.ORDER_HISTORY_TEXT_PAYMENT_SUCCESS.getValue());
        TextView textView2 = getBinding().d;
        Context context2 = getContext();
        textView2.setText(context2 != null ? ViewKt.localize(context2, "store_payment.text.pay_success.text") : null);
        getBinding().d.setContentDescription(bl.a.ORDER_HISTORY_TEXT_PAYMENT_SUCCESS_DESCRIPTION.getValue());
        HyperionButton hyperionButton = getBinding().c;
        Context context3 = getContext();
        hyperionButton.setText(context3 != null ? ViewKt.localize(context3, "store_payment_cta.label.pay_success_btn.text") : null);
        getBinding().c.setContentDescription(bl.a.ORDER_HISTORY_BTN_PAYMENT_SUCCESS.getValue());
        getBinding().c.setOnClickListener(new View.OnClickListener() { // from class: tl.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaymentSuccessFragment.z2(this.a, gVar, view);
            }
        });
    }
}
