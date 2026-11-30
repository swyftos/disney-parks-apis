package com.disney.wdpro.hawkeye.ui.hub.media_menu.factory;

import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.ui.hub.media_menu.HawkeyeMediaTypeMenuItem;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J_\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u001e\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\u000bH&¢\u0006\u0004\b\u0012\u0010\u0013ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/factory/a;", "", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest$d;", "", "guestMediaCount", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest$c;", "availableProductTypes", "Lxr/b;", "menuScreenContent", "Lkotlin/Function3;", "Lpu/b;", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/a;", "", "", "menuActionListener", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/g;", "a", "(Ljava/util/Map;Ljava/util/List;Lxr/b;Lkotlin/jvm/functions/Function3;)Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {
    @NotNull
    List<HawkeyeMediaTypeMenuItem> a(@NotNull Map<HawkeyeHubGuest.d, Integer> guestMediaCount, @NotNull List<? extends HawkeyeHubGuest.c> availableProductTypes, @NotNull xr.b menuScreenContent, @NotNull Function3<? super pu.b, ? super com.disney.wdpro.hawkeye.ui.hub.media_menu.a, ? super Boolean, Unit> menuActionListener);
}
