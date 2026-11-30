package com.disney.wdpro.recommender.core.interfaces;

import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.c;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J7\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H&¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\n\u001a\u00020\t2\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\fH&¢\u0006\u0004\b\n\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH&¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0016\u001a\u00020\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/interfaces/ActivityActions;", "", "Landroidx/fragment/app/Fragment;", "fragment", "Lcom/disney/wdpro/aligator/NavigationEntry$b;", "withAnims", "", "noPush", "withLoginCheck", "", "navigateTo", "(Landroidx/fragment/app/Fragment;Lcom/disney/wdpro/aligator/NavigationEntry$b;ZZ)V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "(Lcom/disney/wdpro/aligator/NavigationEntry;)V", "navigateBack", "()V", "Lcom/disney/wdpro/aligator/c;", "getBaseNavigator", "()Lcom/disney/wdpro/aligator/c;", "setBaseNavigator", "(Lcom/disney/wdpro/aligator/c;)V", "baseNavigator", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ActivityActions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void navigateTo$default(ActivityActions activityActions, Fragment fragment, NavigationEntry.b bVar, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateTo");
        }
        if ((i & 2) != 0) {
            bVar = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        activityActions.navigateTo(fragment, bVar, z, z2);
    }

    @NotNull
    c getBaseNavigator();

    void navigateBack();

    void navigateTo(@NotNull Fragment fragment, @Nullable NavigationEntry.b withAnims, boolean noPush, boolean withLoginCheck);

    void navigateTo(@Nullable NavigationEntry<? extends Object> navigationEntry);

    void setBaseNavigator(@NotNull c cVar);
}
