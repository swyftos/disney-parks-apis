package co.ujet.android.common.util;

import co.ujet.android.UjetPreferredChannel;
import co.ujet.android.clean.entity.menu.channel.Channel;
import co.ujet.android.clean.entity.menu.channel.ChatChannel;
import co.ujet.android.clean.entity.menu.channel.InstantCallChannel;
import co.ujet.android.clean.entity.menu.channel.PstnCallChannel;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/common/util/PreferredChannelUtil;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class PreferredChannelUtil {
    public static final Channel a(List list, UjetPreferredChannel ujetPreferredChannel) {
        if (ujetPreferredChannel != null && ujetPreferredChannel != UjetPreferredChannel.None && list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Channel channel = (Channel) it.next();
                if (channel.getIsEnabled() || channel.getVirtualAgentAvailable()) {
                    if ((((channel instanceof InstantCallChannel) || (channel instanceof PstnCallChannel)) && ujetPreferredChannel == UjetPreferredChannel.UjetPreferredChannelCall) || ((channel instanceof ChatChannel) && ujetPreferredChannel == UjetPreferredChannel.UjetPreferredChannelChat)) {
                        return channel;
                    }
                }
            }
        }
        return null;
    }
}
