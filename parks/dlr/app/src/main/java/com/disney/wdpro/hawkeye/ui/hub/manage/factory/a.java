package com.disney.wdpro.hawkeye.ui.hub.manage.factory;

import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ww.HawkeyeMediaTypeTab;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J+\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/factory/a;", "", "Lir/a;", "content", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest$c;", "availableProductTypes", "Lww/e;", "a", "(Lir/a;Ljava/util/List;)Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {
    @NotNull
    List<HawkeyeMediaTypeTab> a(@NotNull ir.a content, @NotNull List<? extends HawkeyeHubGuest.c> availableProductTypes);
}
