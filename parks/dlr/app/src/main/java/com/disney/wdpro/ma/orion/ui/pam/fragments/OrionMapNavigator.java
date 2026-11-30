package com.disney.wdpro.ma.orion.ui.pam.fragments;

import android.app.Activity;
import com.disney.wdpro.ma.orion.domain.repositories.recommender.OrionMapData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/fragments/OrionMapNavigator;", "", "launchMap", "", "activity", "Landroid/app/Activity;", "mapData", "Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionMapData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionMapNavigator {
    void launchMap(@NotNull Activity activity, @NotNull OrionMapData mapData);
}
