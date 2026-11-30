package com.disney.wdpro.opp.dine.common;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextSwitcher;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.r;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.widget.SnowballHeader;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rx.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 K2\u00020\u0001:\b5:1\u001b76$'Bo\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0016H\u0016¢\u0006\u0004\b$\u0010\u0018J\u0017\u0010'\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(JE\u00101\u001a\u00020\u00162\u0006\u0010*\u001a\u00020)2\b\u0010\u001e\u001a\u0004\u0018\u00010)2\b\u0010+\u001a\u0004\u0018\u00010)2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020%2\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0016H\u0016¢\u0006\u0004\b3\u0010\u0018J\u001d\u00105\u001a\u00020\u00162\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00160\u0019H\u0016¢\u0006\u0004\b5\u0010\u001cJ\u000f\u00106\u001a\u00020\u0016H\u0016¢\u0006\u0004\b6\u0010\u0018J\u0011\u00107\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020%2\u0006\u00109\u001a\u00020%H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020)H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0016H\u0016¢\u0006\u0004\b>\u0010\u0018J\u000f\u0010?\u001a\u00020\u0016H\u0016¢\u0006\u0004\b?\u0010\u0018R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010@R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010AR\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010BR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010CR\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010DR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010ER\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010FR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010GR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00040H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006L"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/b;", "Lux/f;", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "snowballHeader", "Landroidx/fragment/app/r;", "fragmentActivity", "Lcom/disney/wdpro/opp/dine/common/b$a;", "activityPanelBehavior", "Lcom/disney/wdpro/opp/dine/common/b$c;", "blockBackPressBehavior", "Lcom/disney/wdpro/opp/dine/common/b$e;", "nowBrickSetter", "Lcom/disney/wdpro/opp/dine/common/b$b;", "arrivalWindowSelected", "Lcom/disney/wdpro/opp/dine/common/b$h;", "vnManagerActions", "Lcom/disney/wdpro/opp/dine/common/b$g;", "recommendArrivalWindowActions", "Lcom/disney/wdpro/opp/dine/common/b$f;", "orderDetailActions", "<init>", "(Lcom/disney/wdpro/support/widget/SnowballHeader;Landroidx/fragment/app/r;Lcom/disney/wdpro/opp/dine/common/b$a;Lcom/disney/wdpro/opp/dine/common/b$c;Lcom/disney/wdpro/opp/dine/common/b$e;Lcom/disney/wdpro/opp/dine/common/b$b;Lcom/disney/wdpro/opp/dine/common/b$h;Lcom/disney/wdpro/opp/dine/common/b$g;Lcom/disney/wdpro/opp/dine/common/b$f;)V", "", "p", "()V", "Lkotlin/Function0;", "navigationListener", "b", "(Lkotlin/jvm/functions/Function0;)V", "", "title", "setHeaderTitle", "(Ljava/lang/CharSequence;)V", "contentDescription", "l", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "g", "", "show", "f", "(Z)V", "", "message", "tag", "Lcom/disney/wdpro/support/dialog/c$c;", "hierarchy", "withRetry", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "errorBannerListener", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dialog/c$c;ZLcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;)V", "k", "listener", "d", "a", "h", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "currentState", "c", "(Z)Z", "w", "()Ljava/lang/String;", "m", "s", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "Lcom/disney/wdpro/opp/dine/common/b$a;", "Lcom/disney/wdpro/opp/dine/common/b$c;", "Lcom/disney/wdpro/opp/dine/common/b$e;", "Lcom/disney/wdpro/opp/dine/common/b$b;", "Lcom/disney/wdpro/opp/dine/common/b$h;", "Lcom/disney/wdpro/opp/dine/common/b$g;", "Lcom/disney/wdpro/opp/dine/common/b$f;", "Ljava/lang/ref/WeakReference;", "weakFragmentActivity", "Ljava/lang/ref/WeakReference;", "Companion", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class b implements ux.f {
    private final a activityPanelBehavior;
    private final InterfaceC0012b arrivalWindowSelected;
    private final c blockBackPressBehavior;
    private final e nowBrickSetter;
    private final f orderDetailActions;
    private final g recommendArrivalWindowActions;
    private final SnowballHeader snowballHeader;
    private final h vnManagerActions;
    private final WeakReference<r> weakFragmentActivity;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/b$a;", "", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface a {
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.common.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/b$b;", "", "", "w", "()Ljava/lang/String;", "", "m", "()V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface InterfaceC0012b {
        void m();

        String w();
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/b$c;", "", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface c {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/b$e;", "", "", "currentState", "x", "(Z)Z", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface e {
        boolean x(boolean currentState);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/b$f;", "", "", "s", "()V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface f {
        void s();
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/b$g;", "", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface g {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/b$h;", "", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface h {
    }

    @JvmOverloads
    public b(SnowballHeader snowballHeader, r rVar, a aVar, c cVar, e eVar, InterfaceC0012b interfaceC0012b, h hVar, g gVar, f fVar) {
        Intrinsics.checkNotNullParameter(rVar, "fragmentActivity");
        this.snowballHeader = snowballHeader;
        this.activityPanelBehavior = aVar;
        this.blockBackPressBehavior = cVar;
        this.nowBrickSetter = eVar;
        this.arrivalWindowSelected = interfaceC0012b;
        this.vnManagerActions = hVar;
        this.recommendArrivalWindowActions = gVar;
        this.orderDetailActions = fVar;
        this.weakFragmentActivity = new WeakReference<>(rVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(Function0 function0, View view) {
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(Function0 function0, View view) {
        function0.invoke();
    }

    private final void p() {
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            snowballHeader.p();
        }
        k();
    }

    @Override // ux.f
    public void a() {
        Toolbar toolbar;
        Toolbar toolbar2;
        TextSwitcher headerViewTitle;
        Toolbar toolbar3;
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null && (toolbar3 = snowballHeader.getToolbar()) != null) {
            toolbar3.setNavigationIcon((Drawable) null);
        }
        SnowballHeader snowballHeader2 = this.snowballHeader;
        if (snowballHeader2 != null && (headerViewTitle = snowballHeader2.getHeaderViewTitle()) != null) {
            headerViewTitle.setPadding(0, 0, 0, 0);
        }
        SnowballHeader snowballHeader3 = this.snowballHeader;
        if (snowballHeader3 != null && (toolbar2 = snowballHeader3.getToolbar()) != null) {
            toolbar2.setNavigationOnClickListener((View.OnClickListener) null);
        }
        SnowballHeader snowballHeader4 = this.snowballHeader;
        if (snowballHeader4 == null || (toolbar = snowballHeader4.getToolbar()) == null) {
            return;
        }
        toolbar.setNavigationContentDescription((CharSequence) null);
    }

    @Override // ux.f
    public void b(final Function0<Unit> navigationListener) {
        Toolbar toolbar;
        Intrinsics.checkNotNullParameter(navigationListener, "navigationListener");
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader == null || (toolbar = snowballHeader.getToolbar()) == null) {
            return;
        }
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: ux.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.disney.wdpro.opp.dine.common.b.n(navigationListener, view);
            }
        });
    }

    @Override // ux.f
    public boolean c(boolean currentState) {
        e eVar = this.nowBrickSetter;
        if (eVar != null) {
            return eVar.x(currentState);
        }
        return false;
    }

    @Override // ux.f
    public void d(final Function0<Unit> listener) {
        Toolbar toolbar;
        Intrinsics.checkNotNullParameter(listener, "listener");
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader == null || (toolbar = snowballHeader.getToolbar()) == null) {
            return;
        }
        this.snowballHeader.setNavigationIcon(rx.d.ic_close_btn);
        toolbar.setNavigationContentDescription(j.mobile_order_home_back);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: ux.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.disney.wdpro.opp.dine.common.b.o(listener, view);
            }
        });
    }

    @Override // ux.f
    public void e(String message, String title, String tag, com.disney.wdpro.support.dialog.c.c hierarchy, boolean withRetry, ErrorBannerFragment.d errorBannerListener) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(hierarchy, "hierarchy");
        if (tag == null) {
            tag = "OppDine";
        }
        r rVar = this.weakFragmentActivity.get();
        if (rVar == null) {
            return;
        }
        com.disney.wdpro.support.dialog.c.b bVarU = new com.disney.wdpro.support.dialog.c.b(message, tag, rVar).f().t(com.disney.wdpro.support.dialog.c.a.ERROR).u(hierarchy);
        if (title != null && title.length() > 0) {
            bVarU.z(title);
        }
        if (withRetry) {
            bVarU.y();
        }
        if (errorBannerListener != null) {
            bVarU.c(errorBannerListener);
        }
        bVarU.v();
    }

    @Override // ux.f
    public void f(boolean show) {
        if (show) {
            p();
            return;
        }
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            snowballHeader.k();
        }
    }

    @Override // ux.f
    public void g() {
        RelativeLayout rightViewContainer;
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader == null || (rightViewContainer = snowballHeader.getRightViewContainer()) == null) {
            return;
        }
        rightViewContainer.removeAllViews();
    }

    @Override // ux.f
    /* JADX INFO: renamed from: h, reason: from getter */
    public SnowballHeader getSnowballHeader() {
        return this.snowballHeader;
    }

    public void k() {
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            snowballHeader.h();
        }
    }

    public void l(CharSequence title, CharSequence contentDescription) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        if (this.snowballHeader == null) {
            return;
        }
        if (title.length() <= 0) {
            this.snowballHeader.k();
            return;
        }
        this.snowballHeader.setHeaderTitle(title.toString());
        p();
        if (!TextUtils.isEmpty(contentDescription)) {
            this.snowballHeader.setTitleContentDescription(contentDescription.toString());
        } else {
            SnowballHeader snowballHeader = this.snowballHeader;
            snowballHeader.setTitleContentDescription(v00.h.b(snowballHeader.getContext(), title.toString()));
        }
    }

    @Override // ux.f
    public void m() {
        InterfaceC0012b interfaceC0012b = this.arrivalWindowSelected;
        if (interfaceC0012b != null) {
            interfaceC0012b.m();
        }
    }

    @Override // ux.f
    public void s() {
        f fVar = this.orderDetailActions;
        if (fVar != null) {
            fVar.s();
        }
    }

    @Override // ux.f
    public void setHeaderTitle(CharSequence title) {
        Intrinsics.checkNotNullParameter(title, "title");
        l(title, "");
    }

    @Override // ux.f
    public String w() {
        String strW;
        InterfaceC0012b interfaceC0012b = this.arrivalWindowSelected;
        return (interfaceC0012b == null || (strW = interfaceC0012b.w()) == null) ? "" : strW;
    }

    public /* synthetic */ b(SnowballHeader snowballHeader, r rVar, a aVar, c cVar, e eVar, InterfaceC0012b interfaceC0012b, h hVar, g gVar, f fVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(snowballHeader, rVar, (i & 4) != 0 ? null : aVar, (i & 8) != 0 ? null : cVar, (i & 16) != 0 ? null : eVar, (i & 32) != 0 ? null : interfaceC0012b, (i & 64) != 0 ? null : hVar, (i & 128) != 0 ? null : gVar, (i & 256) != 0 ? null : fVar);
    }
}
