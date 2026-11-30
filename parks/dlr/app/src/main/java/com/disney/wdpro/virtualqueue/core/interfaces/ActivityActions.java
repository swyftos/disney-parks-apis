package com.disney.wdpro.virtualqueue.core.interfaces;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.support.widget.SnowballHeader;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001JA\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000b\u001a\u00020\n2\u0010\u0010\u000e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\rH&¢\u0006\u0004\b\u000b\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH&¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0006H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\nH&¢\u0006\u0004\b\u001b\u0010\u0011J\u000f\u0010\u001c\u001a\u00020\nH&¢\u0006\u0004\b\u001c\u0010\u0011J\u000f\u0010\u001d\u001a\u00020\nH&¢\u0006\u0004\b\u001d\u0010\u0011R\u001e\u0010#\u001a\u0004\u0018\u00010\u001e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006$À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/interfaces/ActivityActions;", "", "Landroidx/fragment/app/Fragment;", "fragment", "Lcom/disney/wdpro/aligator/NavigationEntry$b;", "withAnims", "", "noPush", "clearHistory", "withLoginCheck", "", "navigateTo", "(Landroidx/fragment/app/Fragment;Lcom/disney/wdpro/aligator/NavigationEntry$b;ZZZ)V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "(Lcom/disney/wdpro/aligator/NavigationEntry;)V", "navigateBack", "()V", "", "title", "addPtrHint", "setTitle", "(Ljava/lang/String;Z)V", "Landroid/view/View;", "view", "addHeaderRightView", "(Landroid/view/View;)V", "requestEnableBluetooth", "requestEnableLocation", "requestEnablePushNotifications", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getHeader", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "setHeader", "(Lcom/disney/wdpro/support/widget/SnowballHeader;)V", "header", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ActivityActions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void navigateTo$default(ActivityActions activityActions, Fragment fragment, NavigationEntry.b bVar, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateTo");
        }
        if ((i & 2) != 0) {
            bVar = null;
        }
        activityActions.navigateTo(fragment, bVar, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? false : z3);
    }

    static /* synthetic */ void setTitle$default(ActivityActions activityActions, String str, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setTitle");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        activityActions.setTitle(str, z);
    }

    void addHeaderRightView(@NotNull View view);

    @Nullable
    SnowballHeader getHeader();

    void navigateBack();

    void navigateTo(@NotNull Fragment fragment, @Nullable NavigationEntry.b withAnims, boolean noPush, boolean clearHistory, boolean withLoginCheck);

    void navigateTo(@Nullable NavigationEntry<? extends Object> navigationEntry);

    void requestEnableBluetooth();

    void requestEnableLocation();

    void requestEnablePushNotifications();

    void setHeader(@Nullable SnowballHeader snowballHeader);

    void setTitle(@NotNull String title, boolean addPtrHint);
}
