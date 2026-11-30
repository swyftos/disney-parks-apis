package com.disney.wdpro.eservices_ui.commons.checkout;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.disney.wdpro.service.model.resort.ResortItem;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import qr.CheckOutDetailsData;
import qr.CheckoutDetails;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0003012J;\u0010\u000b\u001a\u00020\n2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\u0011\u0010\u000fJ)\u0010\u0012\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010(\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u001cR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010)R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010)R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001e0*8F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\"0*8F¢\u0006\u0006\u001a\u0004\b.\u0010,¨\u00063"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/a;", "Landroidx/lifecycle/r1;", "Lwr/c;", "Lqr/b;", UXProxyConstants.Telemetry.RESULT_KEY, "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "", "balance", "screenTitle", "", "S", "(Lwr/c;Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;Ljava/lang/String;)V", "title", "R", "(Ljava/lang/String;)V", ResortConfigurationModel.MB_DESC_KEY, "Q", "O", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;Ljava/lang/String;)V", "reservationNumber", "facilityId", "T", "(Ljava/lang/String;Ljava/lang/String;)V", "P", "()V", "", "updateCheckoutStart", "Z", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/a$c;", "checkoutStatesMutableLiveData", "Landroidx/lifecycle/r0;", "Lto/b;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/a$a;", "checkoutEventsMutableLiveData", "Lto/b;", "Lqr/a;", "detailsData", "Lqr/a;", "isUpdateCheckoutDone", "Ljava/lang/String;", "Landroidx/lifecycle/m0;", "N", "()Landroidx/lifecycle/m0;", "checkoutStatesLiveData", "M", "checkoutEventsLiveData", "c", "a", "b", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a extends r1 {
    private final to.b<AbstractC0042a> checkoutEventsMutableLiveData;
    private final r0<c> checkoutStatesMutableLiveData;
    private String description;
    private CheckOutDetailsData detailsData;
    private boolean isUpdateCheckoutDone;
    private String title;
    private boolean updateCheckoutStart;

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.checkout.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/a$a;", "", "<init>", "()V", "c", "b", "a", "d", "Lcom/disney/wdpro/eservices_ui/commons/checkout/a$a$a;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/a$a$b;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/a$a$c;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/a$a$d;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class AbstractC0042a {

        /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.checkout.a$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/a$a$a;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/a$a;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0043a extends AbstractC0042a {
        }

        /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.checkout.a$a$b */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/a$a$b;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/a$a;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class b extends AbstractC0042a {
        }

        /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.checkout.a$a$c */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/a$a$c;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/a$a;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class c extends AbstractC0042a {
        }

        /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.checkout.a$a$d */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/a$a$d;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/a$a;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/a$b;", "origin", "Lcom/disney/wdpro/eservices_ui/commons/checkout/a$b;", "a", "()Lcom/disney/wdpro/eservices_ui/commons/checkout/a$b;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class d extends AbstractC0042a {
            private final b origin;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final b getOrigin() {
                return this.origin;
            }
        }

        private AbstractC0042a() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/a$b;", "", "<init>", "(Ljava/lang/String;I)V", "LOAD_CHECK_OUT", "UPDATE_CHECK_OUT", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum b {
        LOAD_CHECK_OUT,
        UPDATE_CHECK_OUT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/a$c;", "", "<init>", "()V", "d", "a", "e", "c", "b", "Lcom/disney/wdpro/eservices_ui/commons/checkout/a$c$a;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/a$c$b;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/a$c$c;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/a$c$d;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/a$c$e;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class c {

        /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.checkout.a$c$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/a$c$a;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/a$c;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0044a extends c {
        }

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/a$c$b;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/a$c;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class b extends c {
        }

        /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.checkout.a$c$c, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/a$c$c;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/a$c;", "Lqr/b;", "checkoutDetails", "Lqr/b;", "a", "()Lqr/b;", "", "isAdult", "Z", "c", "()Z", "updatedCheckout", "b", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0045c extends c {
            public final CheckoutDetails a() {
                throw null;
            }

            public final boolean b() {
                throw null;
            }

            public final boolean c() {
                throw null;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/a$c$d;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/a$c;", "<init>", "()V", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class d extends c {
            public static final d INSTANCE = new d();

            private d() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/a$c$e;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/a$c;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class e extends c {
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.checkout.CheckoutViewModel$loadData$1", f = "CheckoutViewModel.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $balance;
        final /* synthetic */ ResortItem $resortItem;
        final /* synthetic */ String $screenTitle;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ResortItem resortItem, String str, String str2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$resortItem = resortItem;
            this.$screenTitle = str;
            this.$balance = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new d(this.$resortItem, this.$screenTitle, this.$balance, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Object value = a.this.checkoutStatesMutableLiveData.getValue();
                c.d dVar = c.d.INSTANCE;
                if (!Intrinsics.areEqual(value, dVar)) {
                    CheckOutDetailsData checkOutDetailsData = a.this.detailsData;
                    if ((checkOutDetailsData != null ? checkOutDetailsData.getCheckoutDetails() : null) != null) {
                        r0 unused = a.this.checkoutStatesMutableLiveData;
                        CheckOutDetailsData checkOutDetailsData2 = a.this.detailsData;
                        if (checkOutDetailsData2 != null) {
                            checkOutDetailsData2.getCheckoutDetails();
                        }
                        a.E(a.this);
                        throw null;
                    }
                    a.this.checkoutStatesMutableLiveData.setValue(dVar);
                    a.G(a.this);
                    ResortItem resortItem = this.$resortItem;
                    if (resortItem != null) {
                        resortItem.getReservationNumber();
                    }
                    ResortItem resortItem2 = this.$resortItem;
                    if (resortItem2 != null) {
                        resortItem2.getFacilityId();
                    }
                    this.label = 1;
                    throw null;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                a.this.S((wr.c) obj, this.$resortItem, this.$balance, this.$screenTitle);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.checkout.CheckoutViewModel$updateCheckout$1", f = "CheckoutViewModel.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $facilityId;
        final /* synthetic */ String $reservationNumber;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, String str2, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$reservationNumber = str;
            this.$facilityId = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new e(this.$reservationNumber, this.$facilityId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a.this.updateCheckoutStart = true;
                Object value = a.this.checkoutStatesMutableLiveData.getValue();
                c.d dVar = c.d.INSTANCE;
                if (Intrinsics.areEqual(value, dVar)) {
                    return Unit.INSTANCE;
                }
                a.this.checkoutStatesMutableLiveData.setValue(dVar);
                a.G(a.this);
                this.label = 1;
                throw null;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            wr.c cVar = (wr.c) obj;
            if (!(cVar instanceof wr.c.a)) {
                throw new NoWhenBranchMatchedException();
            }
            if (!((Boolean) ((wr.c.a) cVar).a()).booleanValue()) {
                a.this.updateCheckoutStart = false;
                a.F(a.this);
                CheckOutDetailsData unused = a.this.detailsData;
                throw null;
            }
            a.this.updateCheckoutStart = false;
            a.this.isUpdateCheckoutDone = true;
            a.F(a.this);
            CheckOutDetailsData unused2 = a.this.detailsData;
            throw null;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final /* synthetic */ tr.a E(a aVar) {
        aVar.getClass();
        return null;
    }

    public static final /* synthetic */ wr.a F(a aVar) {
        aVar.getClass();
        return null;
    }

    public static final /* synthetic */ rr.a G(a aVar) {
        aVar.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void S(wr.c<? extends CheckoutDetails> result, ResortItem resortItem, String balance, String screenTitle) throws NoWhenBranchMatchedException {
        if (!(result instanceof wr.c.a)) {
            throw new NoWhenBranchMatchedException();
        }
        this.detailsData = new CheckOutDetailsData((CheckoutDetails) ((wr.c.a) result).a(), resortItem, balance, screenTitle);
        throw null;
    }

    public final m0<AbstractC0042a> M() {
        return this.checkoutEventsMutableLiveData;
    }

    public final m0<c> N() {
        return this.checkoutStatesMutableLiveData;
    }

    public final void O(ResortItem resortItem, String screenTitle, String balance) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new d(resortItem, screenTitle, balance, null), 3, (Object) null);
    }

    public final void P() {
        this.checkoutEventsMutableLiveData.setValue(null);
    }

    public final void Q(String description) {
        this.description = description;
    }

    public final void R(String title) {
        this.title = title;
    }

    public final void T(String reservationNumber, String facilityId) {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new e(reservationNumber, facilityId, null), 3, (Object) null);
    }
}
