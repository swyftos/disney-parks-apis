package com.disney.wdpro.opp.dine.mvvm.home.presentation;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import to.b;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0013J\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\tR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/a;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "", "E", "()V", "Landroidx/lifecycle/e0;", "owner", "onCreate", "(Landroidx/lifecycle/e0;)V", "onDestroy", "onResume", "Lto/b;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/a$a;", "homeEventMutableLiveData", "Lto/b;", "", "popHomeListFragmentFromStack", "Z", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class a extends r1 implements DefaultLifecycleObserver {
    private final b<AbstractC0014a> homeEventMutableLiveData;
    private boolean popHomeListFragmentFromStack;

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.presentation.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/a$a;", "", "<init>", "()V", "a", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/a$a$a;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static abstract class AbstractC0014a {

        /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.presentation.a$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/a$a$a;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/a$a;", "<init>", "()V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class C0015a extends AbstractC0014a {
            public static final C0015a INSTANCE = new C0015a();

            private C0015a() {
                super(null);
            }
        }

        public /* synthetic */ AbstractC0014a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private AbstractC0014a() {
        }
    }

    private final void E() {
        s1.a(this);
        throw null;
    }

    public void onCreate(e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        E();
        super.onCreate(owner);
    }

    public void onDestroy(e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        az.a.AS_SOON_AS_POSSIBLE.getId();
        throw null;
    }

    public void onResume(e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (this.popHomeListFragmentFromStack) {
            this.popHomeListFragmentFromStack = false;
            this.homeEventMutableLiveData.setValue(AbstractC0014a.C0015a.INSTANCE);
        }
        super.onResume(owner);
    }
}
