package com.disney.wdpro.mmdp.common.navigation;

import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/mmdp/common/navigation/MmdpBackNavigationNotifierImpl;", "Lcom/disney/wdpro/mmdp/common/navigation/MmdpBackNavigationNotifier;", "<init>", "()V", "onToolbarBackNavigationClicked", "", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "onDeviceBackClicked", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpBackNavigationNotifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpBackNavigationNotifier.kt\ncom/disney/wdpro/mmdp/common/navigation/MmdpBackNavigationNotifierImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,46:1\n1761#2,3:47\n1761#2,3:50\n*S KotlinDebug\n*F\n+ 1 MmdpBackNavigationNotifier.kt\ncom/disney/wdpro/mmdp/common/navigation/MmdpBackNavigationNotifierImpl\n*L\n34#1:47,3\n40#1:50,3\n*E\n"})
public final class MmdpBackNavigationNotifierImpl implements MmdpBackNavigationNotifier {
    @Inject
    public MmdpBackNavigationNotifierImpl() {
    }

    @Override // com.disney.wdpro.mmdp.common.navigation.MmdpBackNavigationNotifier
    public boolean onDeviceBackClicked(@NotNull FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        List listE0 = fragmentManager.E0();
        Intrinsics.checkNotNullExpressionValue(listE0, "getFragments(...)");
        List<MmdpNavigationEventListener> list = listE0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (MmdpNavigationEventListener mmdpNavigationEventListener : list) {
            if ((mmdpNavigationEventListener instanceof MmdpNavigationEventListener) && mmdpNavigationEventListener.onNavigationEvent(MmdpNavigationEventListener.NavigationEvent.DeviceBackButtonClicked.INSTANCE)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.disney.wdpro.mmdp.common.navigation.MmdpBackNavigationNotifier
    public boolean onToolbarBackNavigationClicked(@NotNull FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        List listE0 = fragmentManager.E0();
        Intrinsics.checkNotNullExpressionValue(listE0, "getFragments(...)");
        List<MmdpNavigationEventListener> list = listE0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (MmdpNavigationEventListener mmdpNavigationEventListener : list) {
            if ((mmdpNavigationEventListener instanceof MmdpNavigationEventListener) && mmdpNavigationEventListener.onNavigationEvent(MmdpNavigationEventListener.NavigationEvent.NavigationBarBackClicked.INSTANCE)) {
                return true;
            }
        }
        return false;
    }
}
