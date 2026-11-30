package com.disney.wdpro.opp.dine.mvvm.home.presentation;

import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import au.x;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStoryModel;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.opp.dine.common.MyOrdersActivity;
import com.disney.wdpro.opp.dine.common.d;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.MobileOrderHomeActivity;
import com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsActivity;
import dz.i;
import gz.s;
import jz.b;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lz.o;
import mv.k;
import nz.g;
import ry.h;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 N2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\u0006:\u0001OB\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u000bJ\u000f\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u000bJ\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001e\u0010\u000bJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0011\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u000eH\u0016¢\u0006\u0004\b%\u0010\u000bJ\u000f\u0010&\u001a\u00020\u000eH\u0016¢\u0006\u0004\b&\u0010\u000bJ\u000f\u0010'\u001a\u00020\u000eH\u0016¢\u0006\u0004\b'\u0010\u000bJ\u0011\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b)\u0010*J\u0011\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b,\u0010-J\u0011\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u000eH\u0016¢\u0006\u0004\b1\u0010\u000bJ\u000f\u00102\u001a\u00020\u000eH\u0016¢\u0006\u0004\b2\u0010\u000bJ\u0011\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b4\u00105J)\u0010;\u001a\u00020\u000e2\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u0002062\b\u0010:\u001a\u0004\u0018\u000109H\u0014¢\u0006\u0004\b;\u0010<R\u0016\u0010>\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010?R\u001b\u0010F\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER(\u0010H\u001a\b\u0012\u0004\u0012\u00020A0G8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010M¨\u0006P"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeActivity;", "Lcom/disney/wdpro/opp/dine/common/d;", "Lgz/s$b;", "Llz/o$b;", "Ldz/i$b;", "Lnz/g$b;", "", "Luy/d$b;", "Ljz/b$b;", "Lry/h$b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Liz/a;", "Y", "()Liz/a;", "O0", "S", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryModel;", "mediaStory", "M0", "(Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryModel;)V", "Lau/x;", "finderItem", "Y0", "(Lau/x;)V", "n0", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "Lmz/a;", "L0", "()Lmz/a;", "w0", "y0", "B0", "Lpz/a;", "f1", "()Lpz/a;", "Lkz/a;", "q1", "()Lkz/a;", "Lfz/a;", "K0", "()Lfz/a;", "T", "b0", "Lqy/b;", "f0", "()Lqy/b;", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "isDeepLink", "Z", "isQrCode", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/a;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/a;", "viewModel", "Lpu/i;", "viewModelFactory", "Lpu/i;", "i2", "()Lpu/i;", "setViewModelFactory", "(Lpu/i;)V", "Companion", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderHomeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderHomeActivity.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeActivity\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$2\n*L\n1#1,288:1\n65#2,2:289\n50#2:291\n67#2:292\n40#2,3:293\n43#2:297\n40#3:296\n*S KotlinDebug\n*F\n+ 1 MobileOrderHomeActivity.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeActivity\n*L\n81#1:289,2\n81#1:291\n81#1:292\n68#1:293,3\n68#1:297\n68#1:296\n*E\n"})
public final class MobileOrderHomeActivity extends d implements s.b, o.b, i.b, g.b, uy.d.b, b.InterfaceC0050b, h.b {
    private boolean isDeepLink;
    private boolean isQrCode;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = k.a(new Function0() { // from class: cz.a
        public final Object invoke() {
            return MobileOrderHomeActivity.j2(this.a);
        }
    });
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final a j2(MobileOrderHomeActivity mobileOrderHomeActivity) {
        mobileOrderHomeActivity.i2();
        return (a) v1.d(mobileOrderHomeActivity, (u1.c) null).a(a.class);
    }

    @Override // nz.g.b
    public void B0() {
        ((com.disney.wdpro.commons.d) this).navigator.j();
    }

    @Override // dz.i.b
    public fz.a K0() {
        return null;
    }

    @Override // lz.o.b
    public mz.a L0() {
        return null;
    }

    @Override // gz.s.b
    public void M0(LocationMediaStoryModel mediaStory) {
        Intrinsics.checkNotNullParameter(mediaStory, "mediaStory");
        hideHeaderNoAnimation();
        ((com.disney.wdpro.commons.d) this).navigator.o(g.INSTANCE.a(mediaStory));
    }

    @Override // gz.s.b
    public void O0() {
        ((com.disney.wdpro.commons.d) this).navigator.o(o.INSTANCE.a());
    }

    @Override // gz.s.b
    public void S() {
        ((com.disney.wdpro.commons.d) this).navigator.o(i.INSTANCE.a());
    }

    @Override // dz.i.b
    public void T() {
        c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        if (cVar != null) {
            cVar.o(s.INSTANCE.a(this.isDeepLink, this.isQrCode));
        }
    }

    @Override // gz.s.b
    public iz.a Y() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gz.s.b
    public void Y0(x finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        ((com.disney.wdpro.commons.d) this).navigator.w(MobileOrderFinderDetailsActivity.INSTANCE.a(this, finderItem)).withAnimations(new p70.c()).t(1101).navigate();
    }

    @Override // dz.i.b
    public void b0() {
        ((com.disney.wdpro.commons.d) this).navigator.j();
    }

    @Override // ry.h.b
    public qy.b f0() {
        return null;
    }

    @Override // nz.g.b
    public pz.a f1() {
        return null;
    }

    @Override // uy.d.b
    public c getNavigator() {
        c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        return cVar;
    }

    public final pu.i<a> i2() {
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gz.s.b
    public void n0() {
        ((com.disney.wdpro.commons.d) this).navigator.o(MyOrdersActivity.D2(this));
    }

    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        v00.d.b(this, requestCode, data);
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.common.d
    protected void onCreate(Bundle savedInstanceState) {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.opp.dine.di.OppDineComponentProvider");
        ((jy.b) application).a();
        throw null;
    }

    @Override // jz.b.InterfaceC0050b
    public kz.a q1() {
        return null;
    }

    @Override // lz.o.b
    public void w0() {
        ((com.disney.wdpro.commons.d) this).navigator.d();
        ((com.disney.wdpro.commons.d) this).navigator.o(s.INSTANCE.a(this.isDeepLink, this.isQrCode));
    }

    @Override // lz.o.b
    public void y0() {
        ((com.disney.wdpro.commons.d) this).navigator.o(i.INSTANCE.a());
    }
}
