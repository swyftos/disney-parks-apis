package jz;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.m0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.facilityui.maps.f;
import com.disney.wdpro.facilityui.maps.r;
import com.disney.wdpro.facilityui.maps.s;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.google.common.base.p;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mv.a$c;
import mv.k;
import pu.i;
import u00.g;
import wt.h;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 42\u00020\u0001:\u000256B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\r\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0003J#\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0018\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R(\u0010.\u001a\b\u0012\u0004\u0012\u00020'0-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00067"}, d2 = {"Ljz/b;", "Lcom/disney/wdpro/facilityui/maps/f;", "<init>", "()V", "Ljz/c$a;", "event", "", "y2", "(Ljz/c$a;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "z2", "Lcom/disney/wdpro/facilityui/maps/r;", "mapConfiguration", "Lwt/h;", "mapProvider", "Lcom/disney/wdpro/facilityui/maps/s;", "getMapLocationChangeListener", "(Lcom/disney/wdpro/facilityui/maps/r;Lwt/h;)Lcom/disney/wdpro/facilityui/maps/s;", "Lcom/disney/wdpro/facilityui/maps/a$a;", "mapDisplayMode", "()Lcom/disney/wdpro/facilityui/maps/a$a;", "", "shouldBeVisibleOnReload", "()Z", "Ljz/b$b;", "listener", "Ljz/b$b;", "Ljz/c;", "viewModel$delegate", "Lkotlin/Lazy;", "w2", "()Ljz/c;", "viewModel", "Lpu/i;", "viewModelFactory", "Lpu/i;", "x2", "()Lpu/i;", "setViewModelFactory", "(Lpu/i;)V", "Companion", "b", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderHomeMapWidgetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderHomeMapWidgetFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/MobileOrderHomeMapWidgetFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$1\n*L\n1#1,103:1\n65#2,2:104\n50#2:106\n67#2:107\n34#2,3:108\n37#2:112\n34#3:111\n*S KotlinDebug\n*F\n+ 1 MobileOrderHomeMapWidgetFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/MobileOrderHomeMapWidgetFragment\n*L\n55#1:104,2\n55#1:106\n55#1:107\n36#1:108,3\n36#1:112\n36#1:111\n*E\n"})
public final class b extends f {
    private InterfaceC0050b listener;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = k.a(new Function0() { // from class: jz.a
        public final Object invoke() {
            return b.A2(this.a);
        }
    });

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: jz.b$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ljz/b$a;", "", "<init>", "()V", "Ljz/b;", "a", "()Ljz/b;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b a() {
            return new b();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: jz.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Ljz/b$b;", "", "Lkz/a;", "q1", "()Lkz/a;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface InterfaceC0050b {
        kz.a q1();
    }

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"jz/b$c", "Lcom/disney/wdpro/facilityui/maps/s;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class c extends s {
        c(r rVar, h hVar) {
            super(rVar, hVar);
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$observe$1\n+ 2 MobileOrderHomeMapWidgetFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/MobileOrderHomeMapWidgetFragment\n*L\n1#1,67:1\n55#2:68\n*E\n"})
    public static final class d implements Function1<jz.c.a, Unit> {
        public d() {
        }

        public final void a(jz.c.a aVar) {
            b.this.y2(aVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final jz.c A2(b bVar) {
        bVar.x2();
        return (jz.c) v1.c(bVar, (u1.c) null).a(jz.c.class);
    }

    private final jz.c w2() {
        return (jz.c) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y2(jz.c.a event) {
        if (event instanceof jz.c.a.C0051a) {
            recenterToGuestLocation();
        }
    }

    protected s getMapLocationChangeListener(r mapConfiguration, h mapProvider) {
        return new c(mapConfiguration, mapProvider);
    }

    public com.disney.wdpro.facilityui.maps.a.a mapDisplayMode() {
        return com.disney.wdpro.facilityui.maps.a.a.MINI_MAP;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super/*com.disney.wdpro.commons.f*/.onAttach(context);
        p.F(context instanceof InterfaceC0050b, "activity must implement " + InterfaceC0050b.class.getName(), new Object[0]);
        this.listener = (InterfaceC0050b) context;
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        InterfaceC0050b interfaceC0050b = this.listener;
        if (interfaceC0050b != null) {
            interfaceC0050b.q1();
        }
    }

    public void onResume() {
        super.onResume();
        z2();
        g.f(getLocateMeButton());
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        m0<jz.c.a> m0VarE = w2().E();
        mv.a.a(this, m0VarE);
        m0VarE.observe(this, new a$c(new d()));
    }

    public boolean shouldBeVisibleOnReload() {
        return true;
    }

    public final i<jz.c> x2() {
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void z2() {
    }
}
