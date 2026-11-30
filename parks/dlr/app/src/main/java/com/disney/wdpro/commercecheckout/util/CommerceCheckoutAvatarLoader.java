package com.disney.wdpro.commercecheckout.util;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.service.model.Avatar;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0004J\b\u0010\u0002\u001a\u00020\u0003H'¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commercecheckout/util/CommerceCheckoutAvatarLoader;", "", "getAvatarEntries", "Lcom/disney/wdpro/commercecheckout/util/CommerceCheckoutAvatarLoader$CommerceCheckoutAvatarLoadEvent;", "CommerceCheckoutAvatarLoadEvent", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CommerceCheckoutAvatarLoader {

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/commercecheckout/util/CommerceCheckoutAvatarLoader$CommerceCheckoutAvatarLoadEvent;", "Lcom/disney/wdpro/commons/t;", "", "Lcom/disney/wdpro/service/model/Avatar;", "<init>", "()V", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CommerceCheckoutAvatarLoadEvent extends t<List<? extends Avatar>> {
    }

    @UIEvent
    @NotNull
    CommerceCheckoutAvatarLoadEvent getAvatarEntries();
}
