package com.disney.wdpro.eservices_ui.commons.checkout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.lifecycle.m0;
import androidx.lifecycle.q;
import androidx.lifecycle.u1;
import androidx.lifecycle.x1;
import androidx.lifecycle.z1;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.eservices_ui.commons.checkout.CheckOutView;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import ln0.k;
import qm.r;
import qr.CheckoutDetails;
import r80.f;
import r80.g;
import r80.h;
import r80.i;
import sr.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 N2\u00020\u0001:\u0002OPB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010\"\u001a\u0004\u0018\u00010\n2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010\fJ\u0017\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\b)\u0010\fJ\u000f\u0010*\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010\fJ\u000f\u0010+\u001a\u00020\nH\u0002¢\u0006\u0004\b+\u0010\fJ\u0019\u0010,\u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\nH\u0002¢\u0006\u0004\b.\u0010\fJ\u000f\u0010/\u001a\u00020\nH\u0002¢\u0006\u0004\b/\u0010\fJ\u000f\u00100\u001a\u00020\nH\u0002¢\u0006\u0004\b0\u0010\fJ\u000f\u00101\u001a\u00020\nH\u0002¢\u0006\u0004\b1\u0010\fJ\u000f\u00102\u001a\u00020\nH\u0002¢\u0006\u0004\b2\u0010\fJ\u000f\u00103\u001a\u00020\nH\u0002¢\u0006\u0004\b3\u0010\fR\"\u00105\u001a\u0002048\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0018\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010A\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010C\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010BR\u0016\u0010D\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010BR\u001d\u0010J\u001a\u0004\u0018\u00010E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006Q"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckOutView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "onAttachedToWindow", "()V", "onDetachedFromWindow", "", "getScreenTitle", "()Ljava/lang/String;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckOutView$a;", "checkOutListener", "setListener", "(Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckOutView$a;)V", "Lcom/disney/wdpro/eservices_ui/commons/checkout/a$c;", "state", "i", "(Lcom/disney/wdpro/eservices_ui/commons/checkout/a$c;)V", "Lcom/disney/wdpro/eservices_ui/commons/checkout/a$a;", "event", "f", "(Lcom/disney/wdpro/eservices_ui/commons/checkout/a$a;)V", "Lcom/disney/wdpro/eservices_ui/commons/checkout/a$c$c;", "p", "(Lcom/disney/wdpro/eservices_ui/commons/checkout/a$c$c;)V", "Lqr/c;", "contentElements", "k", "(Lqr/c;)Lkotlin/Unit;", "l", "", "enable", "m", "(Z)V", "j", "q", "n", "r", "(Lqr/c;)V", "s", "o", "g", "h", "e", "d", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory$resort_commons_release", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory$resort_commons_release", "(Landroidx/lifecycle/u1$c;)V", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "balance", "Ljava/lang/String;", "screenTitle", "checkoutLoaderReportTag", "Lcom/disney/wdpro/eservices_ui/commons/checkout/a;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/eservices_ui/commons/checkout/a;", "viewModel", "Lsr/b;", "binding", "Lsr/b;", "Companion", "a", "b", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckOutView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckOutView.kt\ncom/disney/wdpro/eservices_ui/commons/checkout/CheckOutView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewModelProviderGet.kt\nandroidx/lifecycle/ViewModelProviderGetKt\n*L\n1#1,465:1\n1#2:466\n29#3:467\n*S KotlinDebug\n*F\n+ 1 CheckOutView.kt\ncom/disney/wdpro/eservices_ui/commons/checkout/CheckOutView\n*L\n67#1:467\n*E\n"})
public final class CheckOutView extends LinearLayout {
    private String balance;
    private final b binding;
    private String checkoutLoaderReportTag;
    private ResortItem resortItem;
    private p0 scope;
    private String screenTitle;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    @Inject
    public u1.c viewModelFactory;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckOutView$a;", "", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.disney.wdpro.eservices_ui.commons.checkout.a.b.values().length];
            try {
                iArr[com.disney.wdpro.eservices_ui.commons.checkout.a.b.LOAD_CHECK_OUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.disney.wdpro.eservices_ui.commons.checkout.a.b.UPDATE_CHECK_OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/a$c;", "it", "", "<anonymous>", "(Lcom/disney/wdpro/eservices_ui/commons/checkout/a$c;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.checkout.CheckOutView$onAttachedToWindow$1", f = "CheckOutView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<com.disney.wdpro.eservices_ui.commons.checkout.a.c, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.disney.wdpro.eservices_ui.commons.checkout.a.c cVar, Continuation<? super Unit> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = CheckOutView.this.new d(continuation);
            dVar.L$0 = obj;
            return dVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            com.disney.wdpro.eservices_ui.commons.checkout.a.c cVar = (com.disney.wdpro.eservices_ui.commons.checkout.a.c) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CheckOutView.this.i(cVar);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/a$a;", "it", "", "<anonymous>", "(Lcom/disney/wdpro/eservices_ui/commons/checkout/a$a;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.checkout.CheckOutView$onAttachedToWindow$2", f = "CheckOutView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<com.disney.wdpro.eservices_ui.commons.checkout.a.AbstractC0042a, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.disney.wdpro.eservices_ui.commons.checkout.a.AbstractC0042a abstractC0042a, Continuation<? super Unit> continuation) {
            return create(abstractC0042a, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = CheckOutView.this.new e(continuation);
            eVar.L$0 = obj;
            return eVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            com.disney.wdpro.eservices_ui.commons.checkout.a.AbstractC0042a abstractC0042a = (com.disney.wdpro.eservices_ui.commons.checkout.a.AbstractC0042a) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CheckOutView.this.f(abstractC0042a);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CheckOutView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    private final void d() {
        clearFocus();
        sendAccessibilityEvent(65536);
        setImportantForAccessibility(2);
        setFocusable(0);
    }

    private final void e() {
        setImportantForAccessibility(1);
        setFocusable(1);
        requestFocus();
        sendAccessibilityEvent(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void f(com.disney.wdpro.eservices_ui.commons.checkout.a.AbstractC0042a event) throws NoWhenBranchMatchedException {
        if (event != null) {
            if (event instanceof com.disney.wdpro.eservices_ui.commons.checkout.a.AbstractC0042a.c) {
                n();
                g();
                return;
            }
            String str = "UpdateCheckout";
            if (event instanceof com.disney.wdpro.eservices_ui.commons.checkout.a.AbstractC0042a.b) {
                this.checkoutLoaderReportTag = "UpdateCheckout";
                q();
                com.disney.wdpro.eservices_ui.commons.checkout.a viewModel = getViewModel();
                if (viewModel != null) {
                    ResortItem resortItem = this.resortItem;
                    String reservationNumber = resortItem != null ? resortItem.getReservationNumber() : null;
                    ResortItem resortItem2 = this.resortItem;
                    viewModel.T(reservationNumber, resortItem2 != null ? resortItem2.getFacilityId() : null);
                    return;
                }
                return;
            }
            if (event instanceof com.disney.wdpro.eservices_ui.commons.checkout.a.AbstractC0042a.C0043a) {
                m(true);
                g();
                return;
            }
            if (!(event instanceof com.disney.wdpro.eservices_ui.commons.checkout.a.AbstractC0042a.d)) {
                throw new NoWhenBranchMatchedException();
            }
            com.disney.wdpro.eservices_ui.commons.checkout.a.AbstractC0042a.d dVar = (com.disney.wdpro.eservices_ui.commons.checkout.a.AbstractC0042a.d) event;
            com.disney.wdpro.eservices_ui.commons.checkout.a.b origin = dVar.getOrigin();
            int[] iArr = c.$EnumSwitchMapping$0;
            int i = iArr[origin.ordinal()];
            if (i == 1) {
                str = "LoadCheckout";
            } else if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this.checkoutLoaderReportTag = str;
            q();
            int i2 = iArr[dVar.getOrigin().ordinal()];
            if (i2 == 1) {
                com.disney.wdpro.eservices_ui.commons.checkout.a viewModel2 = getViewModel();
                if (viewModel2 != null) {
                    viewModel2.O(this.resortItem, this.screenTitle, this.balance);
                    return;
                }
                return;
            }
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            com.disney.wdpro.eservices_ui.commons.checkout.a viewModel3 = getViewModel();
            if (viewModel3 != null) {
                ResortItem resortItem3 = this.resortItem;
                String reservationNumber2 = resortItem3 != null ? resortItem3.getReservationNumber() : null;
                ResortItem resortItem4 = this.resortItem;
                viewModel3.T(reservationNumber2, resortItem4 != null ? resortItem4.getFacilityId() : null);
            }
        }
    }

    private final void g() {
        m0<com.disney.wdpro.eservices_ui.commons.checkout.a.AbstractC0042a> m0VarM;
        d();
        b bVar = this.binding;
        com.disney.wdpro.eservices_ui.commons.checkout.a viewModel = getViewModel();
        com.disney.wdpro.eservices_ui.commons.checkout.a.AbstractC0042a abstractC0042a = (viewModel == null || (m0VarM = viewModel.M()) == null) ? null : (com.disney.wdpro.eservices_ui.commons.checkout.a.AbstractC0042a) m0VarM.getValue();
        if (abstractC0042a instanceof com.disney.wdpro.eservices_ui.commons.checkout.a.AbstractC0042a.d) {
            h();
            return;
        }
        if (abstractC0042a instanceof com.disney.wdpro.eservices_ui.commons.checkout.a.AbstractC0042a.C0043a) {
            bVar.checkOutBtnStart.requestFocus();
            bVar.checkOutBtnStart.sendAccessibilityEvent(8);
        } else if (abstractC0042a instanceof com.disney.wdpro.eservices_ui.commons.checkout.a.AbstractC0042a.b) {
            bVar.checkOutTitle.requestFocus();
            bVar.checkOutTitle.sendAccessibilityEvent(8);
        } else if (abstractC0042a instanceof com.disney.wdpro.eservices_ui.commons.checkout.a.AbstractC0042a.c) {
            bVar.checkOutConfirmationTitle.requestFocus();
            bVar.checkOutConfirmationTitle.sendAccessibilityEvent(8);
        }
    }

    private final com.disney.wdpro.eservices_ui.commons.checkout.a getViewModel() {
        return (com.disney.wdpro.eservices_ui.commons.checkout.a) this.viewModel.getValue();
    }

    private final void h() {
        m0<com.disney.wdpro.eservices_ui.commons.checkout.a.c> m0VarN;
        b bVar = this.binding;
        com.disney.wdpro.eservices_ui.commons.checkout.a viewModel = getViewModel();
        com.disney.wdpro.eservices_ui.commons.checkout.a.c cVar = (viewModel == null || (m0VarN = viewModel.N()) == null) ? null : (com.disney.wdpro.eservices_ui.commons.checkout.a.c) m0VarN.getValue();
        if (cVar instanceof com.disney.wdpro.eservices_ui.commons.checkout.a.c.C0044a) {
            bVar.checkOutErrorDescription.requestFocus();
            bVar.checkOutErrorDescription.sendAccessibilityEvent(8);
        } else if (cVar instanceof com.disney.wdpro.eservices_ui.commons.checkout.a.c.e) {
            bVar.checkOutErrorDescription.requestFocus();
            bVar.checkOutErrorDescription.sendAccessibilityEvent(8);
        } else if (cVar instanceof com.disney.wdpro.eservices_ui.commons.checkout.a.c.C0045c) {
            bVar.checkOutTitle.requestFocus();
            bVar.checkOutTitle.sendAccessibilityEvent(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void i(com.disney.wdpro.eservices_ui.commons.checkout.a.c state) throws NoWhenBranchMatchedException {
        if (state instanceof com.disney.wdpro.eservices_ui.commons.checkout.a.c.d) {
            q();
            e();
            return;
        }
        if (state instanceof com.disney.wdpro.eservices_ui.commons.checkout.a.c.C0045c) {
            p((com.disney.wdpro.eservices_ui.commons.checkout.a.c.C0045c) state);
            g();
            return;
        }
        if (state instanceof com.disney.wdpro.eservices_ui.commons.checkout.a.c.C0044a) {
            o();
            g();
        } else if (state instanceof com.disney.wdpro.eservices_ui.commons.checkout.a.c.b) {
            j();
            setVisibility(8);
        } else {
            if (!(state instanceof com.disney.wdpro.eservices_ui.commons.checkout.a.c.e)) {
                throw new NoWhenBranchMatchedException();
            }
            s();
            g();
        }
    }

    private final void j() {
        this.binding.checkOutLoader.stop();
        this.binding.checkOutLoader.setVisibility(8);
    }

    private final Unit k(qr.c contentElements) {
        return null;
    }

    private final void l() {
        String strA = vr.b.a(getContext().getString(kr.e.check_out_title));
        String strA2 = vr.b.a(getContext().getString(kr.e.check_out_error_description));
        com.disney.wdpro.eservices_ui.commons.checkout.a viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.R(strA);
        }
        com.disney.wdpro.eservices_ui.commons.checkout.a viewModel2 = getViewModel();
        if (viewModel2 != null) {
            viewModel2.Q(strA2);
        }
    }

    private final void m(boolean enable) {
        b bVar = this.binding;
        bVar.checkOutTitleIcon.setVisibility(8);
        bVar.checkOutTitle.setVisibility(0);
        bVar.checkOutDescription.setVisibility(0);
        bVar.checkOutBtnStart.setVisibility(0);
        bVar.checkOutBtnStart.setEnabled(enable);
        bVar.checkOutConfirmationGroup.setVisibility(8);
        j();
        bVar.checkOutErrorDescription.setVisibility(8);
        bVar.checkOutRetryGroup.setVisibility(8);
    }

    private final void n() {
        b bVar = this.binding;
        bVar.checkOutTitleIcon.setVisibility(8);
        bVar.checkOutTitle.setVisibility(0);
        bVar.checkOutDescription.setVisibility(0);
        bVar.checkOutBtnStart.setVisibility(8);
        bVar.checkOutConfirmationGroup.setVisibility(0);
        j();
        bVar.checkOutErrorDescription.setVisibility(8);
        bVar.checkOutRetryGroup.setVisibility(8);
    }

    private final void o() {
        setVisibility(0);
        b bVar = this.binding;
        bVar.checkOutTitleIcon.setVisibility(8);
        j();
        bVar.checkOutConfirmationGroup.setVisibility(8);
        bVar.checkOutTitle.setText(vr.b.a(getContext().getString(kr.e.check_out_title)));
        bVar.checkOutTitle.setVisibility(0);
        bVar.checkOutDescription.setText(vr.b.a(getContext().getString(kr.e.check_out_description)));
        bVar.checkOutBtnStart.setVisibility(8);
        bVar.checkOutDescription.setVisibility(0);
        bVar.checkOutErrorDescription.setText(vr.b.a(getContext().getString(kr.e.check_out_error_description)));
        bVar.checkOutErrorDescription.setVisibility(0);
        bVar.checkOutRetryText.setText(vr.b.a(getContext().getString(kr.e.check_out_retry_text)));
        bVar.checkOutRetryText.setContentDescription(vr.b.a(getContext().getString(kr.e.check_out_retry_content_description)));
        bVar.checkOutRetryGroup.setVisibility(0);
    }

    private final void p(com.disney.wdpro.eservices_ui.commons.checkout.a.c.C0045c state) {
        String lowerCase;
        String checkoutSectionStatus;
        setVisibility(0);
        if (state.b()) {
            CheckoutDetails checkoutDetailsA = state.a();
            if (checkoutDetailsA != null) {
                checkoutDetailsA.b();
            }
            r(null);
            return;
        }
        CheckoutDetails checkoutDetailsA2 = state.a();
        if (checkoutDetailsA2 != null) {
            checkoutDetailsA2.b();
        }
        k(null);
        CheckoutDetails checkoutDetailsA3 = state.a();
        if (checkoutDetailsA3 == null || (checkoutSectionStatus = checkoutDetailsA3.getCheckoutSectionStatus()) == null) {
            lowerCase = null;
        } else {
            lowerCase = checkoutSectionStatus.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (lowerCase != null) {
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != -1537369595) {
                if (iHashCode != -1422950650) {
                    if (iHashCode == 270940796 && lowerCase.equals("disabled")) {
                        m(false);
                        return;
                    }
                } else if (lowerCase.equals("active")) {
                    m(state.c());
                    return;
                }
            } else if (lowerCase.equals("post_checkout")) {
                state.a().b();
                r(null);
                return;
            }
        }
        o();
    }

    private final void q() {
        b bVar = this.binding;
        bVar.checkOutTitleIcon.setVisibility(8);
        bVar.checkOutTitle.setVisibility(8);
        bVar.checkOutDescription.setVisibility(8);
        bVar.checkOutBtnStart.setVisibility(8);
        bVar.checkOutConfirmationGroup.setVisibility(8);
        bVar.checkOutErrorDescription.setVisibility(8);
        bVar.checkOutRetryGroup.setVisibility(8);
        bVar.checkOutLoader.q(new g((String) null, new i(vr.b.a(getContext().getString(kr.e.checkout_loading_message)), (String) null, (Integer) null, 6, (DefaultConstructorMarker) null), h.SMALL, f.STACKED, r80.d.LOTTIE, (Function0) null, (Function0) null, 97, (DefaultConstructorMarker) null), new r80.a(this.checkoutLoaderReportTag, CheckOutView.class.getName(), r.c.ESERVICES, r.b.FULL, MapsKt.emptyMap()));
        bVar.checkOutLoader.B();
        bVar.checkOutLoader.setVisibility(0);
    }

    private final void r(qr.c contentElements) {
        b bVar = this.binding;
        bVar.checkOutTitleIcon.setVisibility(0);
        bVar.checkOutTitle.setVisibility(0);
        bVar.checkOutDescription.setVisibility(0);
        j();
        bVar.checkOutBtnStart.setVisibility(8);
        bVar.checkOutConfirmationGroup.setVisibility(8);
        bVar.checkOutErrorDescription.setVisibility(8);
        bVar.checkOutRetryGroup.setVisibility(8);
    }

    private final void s() {
        b bVar = this.binding;
        bVar.checkOutTitleIcon.setVisibility(8);
        j();
        bVar.checkOutConfirmationGroup.setVisibility(8);
        bVar.checkOutBtnStart.setVisibility(8);
        bVar.checkOutTitle.setVisibility(0);
        bVar.checkOutDescription.setVisibility(0);
        bVar.checkOutErrorDescription.setVisibility(0);
        bVar.checkOutRetryGroup.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.eservices_ui.commons.checkout.a t(CheckOutView checkOutView) {
        x1 x1VarA = z1.a(checkOutView);
        if (x1VarA != null) {
            return (com.disney.wdpro.eservices_ui.commons.checkout.a) new u1(x1VarA, checkOutView.getViewModelFactory$resort_commons_release()).c(Reflection.getOrCreateKotlinClass(com.disney.wdpro.eservices_ui.commons.checkout.a.class));
        }
        return null;
    }

    public final String getScreenTitle() {
        return this.screenTitle;
    }

    public final u1.c getViewModelFactory$resort_commons_release() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        m0<com.disney.wdpro.eservices_ui.commons.checkout.a.AbstractC0042a> m0VarM;
        ln0.i iVarA;
        ln0.i iVarT;
        m0<com.disney.wdpro.eservices_ui.commons.checkout.a.c> m0VarN;
        ln0.i iVarA2;
        ln0.i iVarT2;
        super.onAttachedToWindow();
        if (getViewModel() == null) {
            setVisibility(8);
            return;
        }
        this.scope = q0.a(b3.b((f2) null, 1, (Object) null).plus(g1.c()));
        com.disney.wdpro.eservices_ui.commons.checkout.a viewModel = getViewModel();
        if (viewModel != null && (m0VarN = viewModel.N()) != null && (iVarA2 = q.a(m0VarN)) != null && (iVarT2 = k.T(iVarA2, new d(null))) != null) {
            p0 p0Var = this.scope;
            Intrinsics.checkNotNull(p0Var);
            k.O(iVarT2, p0Var);
        }
        com.disney.wdpro.eservices_ui.commons.checkout.a viewModel2 = getViewModel();
        if (viewModel2 != null && (m0VarM = viewModel2.M()) != null && (iVarA = q.a(m0VarM)) != null && (iVarT = k.T(iVarA, new e(null))) != null) {
            p0 p0Var2 = this.scope;
            Intrinsics.checkNotNull(p0Var2);
            k.O(iVarT, p0Var2);
        }
        l();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.binding.checkOutLoader.stop();
        com.disney.wdpro.eservices_ui.commons.checkout.a viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.P();
        }
        p0 p0Var = this.scope;
        if (p0Var != null) {
            q0.f(p0Var, (CancellationException) null, 1, (Object) null);
        }
        this.scope = null;
    }

    public final void setListener(a checkOutListener) {
        Intrinsics.checkNotNullParameter(checkOutListener, "checkOutListener");
    }

    public final void setViewModelFactory$resort_commons_release(u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CheckOutView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        this.checkoutLoaderReportTag = "LoadCheckout";
        this.viewModel = LazyKt.lazy(new Function0() { // from class: nr.a
            public final Object invoke() {
                return CheckOutView.t(this.a);
            }
        });
        b bVarB = b.b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(bVarB, "inflate(...)");
        this.binding = bVarB;
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.commons.component.ResortCommonsComponentProvider");
        ((or.b) applicationContext).a();
        throw null;
    }

    public /* synthetic */ CheckOutView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
