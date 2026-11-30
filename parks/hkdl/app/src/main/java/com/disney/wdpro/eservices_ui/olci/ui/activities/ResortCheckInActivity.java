package com.disney.wdpro.eservices_ui.olci.ui.activities;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import androidx.activity.s;
import androidx.lifecycle.t1;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import bs.a;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import com.disney.wdpro.payments.models.m;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 D2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0003:\u0001'B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000b2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ3\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u001d2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J+\u0010'\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\b2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\b2\u0006\u0010-\u001a\u00020\u000bH\u0016¢\u0006\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001b\u0010C\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B¨\u0006E"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/activities/ResortCheckInActivity;", "Lcom/disney/wdpro/commons/d;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$b;", "", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "loaded", "", "error", "f", "(ZLjava/lang/Throwable;)V", "ready", "", "Lr30/a;", "cards", "e", "(ZLjava/util/List;)V", "", "title", "subtitle", "j0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "processed", "Lcom/disney/wdpro/payments/models/m;", "canRetry", "d", "(ZLcom/disney/wdpro/payments/models/m;Ljava/lang/Throwable;Z)V", "Ln30/c;", "event", "o", "(Ln30/c;)V", "", "contextMap", "a", "(Ln30/c;Ljava/util/Map;)V", "Lr30/b;", "card", "h", "(Lr30/b;)V", "canModify", "g", "(Z)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "U1", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lbs/a;", "binding", "Lbs/a;", "getBinding", "()Lbs/a;", "W1", "(Lbs/a;)V", "Les/a;", "checkInViewModel$delegate", "Lkotlin/Lazy;", "T1", "()Les/a;", "checkInViewModel", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResortCheckInActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortCheckInActivity.kt\ncom/disney/wdpro/eservices_ui/olci/ui/activities/ResortCheckInActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n*L\n1#1,315:1\n70#2,11:316\n*S KotlinDebug\n*F\n+ 1 ResortCheckInActivity.kt\ncom/disney/wdpro/eservices_ui/olci/ui/activities/ResortCheckInActivity\n*L\n55#1:316,11\n*E\n"})
public final class ResortCheckInActivity extends d implements PaymentFragment.b {
    public a binding;

    /* JADX INFO: renamed from: checkInViewModel$delegate, reason: from kotlin metadata */
    private final Lazy checkInViewModel = new t1(Reflection.getOrCreateKotlinClass(es.a.class), new b(this), new Function0() { // from class: cs.a
        public final Object invoke() {
            return ResortCheckInActivity.S1(this.a);
        }
    }, new c(null, this));

    @Inject
    public u1.c viewModelFactory;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nActivityViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt$viewModels$3\n*L\n1#1,83:1\n*E\n"})
    public static final class b implements Function0<w1> {
        final /* synthetic */ s $this_viewModels;

        public b(s sVar) {
            this.$this_viewModels = sVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final w1 invoke() {
            return this.$this_viewModels.getViewModelStore();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nActivityViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt$viewModels$4\n*L\n1#1,83:1\n*E\n"})
    public static final class c implements Function0<t5.a> {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ s $this_viewModels;

        public c(Function0 function0, s sVar) {
            this.$extrasProducer = function0;
            this.$this_viewModels = sVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final t5.a invoke() {
            t5.a aVar;
            Function0 function0 = this.$extrasProducer;
            return (function0 == null || (aVar = (t5.a) function0.invoke()) == null) ? this.$this_viewModels.getDefaultViewModelCreationExtras() : aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1.c S1(ResortCheckInActivity resortCheckInActivity) {
        return resortCheckInActivity.U1();
    }

    private final es.a T1() {
        return (es.a) this.checkInViewModel.getValue();
    }

    public /* bridge */ void B(boolean z, g30.a aVar) {
        super.B(z, aVar);
    }

    public final u1.c U1() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public /* bridge */ void V1() {
        super.V1();
    }

    public final void W1(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.binding = aVar;
    }

    public void a(n30.c event, Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
    }

    public /* bridge */ void b(String str) {
        super.b(str);
    }

    public /* bridge */ void c(boolean z) {
        super.c(z);
    }

    public void d(boolean processed, m cards, Throwable error, boolean canRetry) {
        T1().F(new zr.b.OnCardsProcessed(processed, cards, error, canRetry));
    }

    public void e(boolean ready, List<r30.a> cards) {
        T1().F(new zr.b.OnReadyToProcess(ready, cards));
    }

    public void f(boolean loaded, Throwable error) {
        T1().F(new zr.b.OnSessionLoaded(loaded, error));
    }

    public void g(boolean canModify) {
    }

    public void h(r30.b card) {
        Intrinsics.checkNotNullParameter(card, "card");
    }

    public /* bridge */ void i(boolean z) {
        super.i(z);
    }

    public void j0(String title, String subtitle, Throwable error) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        T1().F(new zr.b.OnError(title, subtitle, error));
    }

    public /* bridge */ void j1(double d) {
        super.j1(d);
    }

    public void o(n30.c event) {
        Intrinsics.checkNotNullParameter(event, "event");
        T1().F(new zr.b.OnUserEvent(event));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.d
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        a aVarC = a.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(aVarC, "inflate(...)");
        W1(aVarC);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            extras.getString("extra_page_key");
        }
        Bundle extras2 = getIntent().getExtras();
        if (extras2 != null) {
            extras2.getString("extra_reservation_number");
        }
        Bundle extras3 = getIntent().getExtras();
        if (extras3 != null) {
            extras3.getBoolean("extra_lobby_check_in");
        }
        Bundle extras4 = getIntent().getExtras();
        if (extras4 != null) {
            extras4.getLong("extra_qr_scan_time");
        }
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.component.ResortOlciComponentProvider");
        ((yr.b) application).a();
        throw null;
    }

    public /* bridge */ void v(r30.b bVar) {
        super.v(bVar);
    }

    public /* bridge */ void y() {
        super.y();
    }
}
