package com.disney.wdpro.zootopia_ui_lib;

import com.disney.wdpro.zootopia_ui_lib.mailbox.ZootopiaMailBoxListActivity;
import com.disney.wdpro.zootopia_ui_lib.mailbox.ZootopiaMailBoxListFragment;
import com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity;
import com.disney.wdpro.zootopia_ui_lib.ticketlist.ZootopiaChooseTicketActivity;
import com.disney.wdpro.zootopia_ui_lib.ticketlist.ZootopiaChooseTicketFragment;
import com.disney.wdpro.zootopia_ui_lib.video.ZootopiaWelcomePageVideoActivity;
import com.networkbench.agent.impl.floatbtnmanager.ActionFloatingViewItem;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0006H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\bH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u000bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaUIComponent;", "", "inject", "", ActionFloatingViewItem.a, "Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/ZootopiaChooseTicketActivity;", "Lcom/disney/wdpro/zootopia_ui_lib/video/ZootopiaWelcomePageVideoActivity;", "Lcom/disney/wdpro/zootopia_ui_lib/share/ZootopiaShareActivity;", "Lcom/disney/wdpro/zootopia_ui_lib/mailbox/ZootopiaMailBoxListActivity;", "fragment", "Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/ZootopiaChooseTicketFragment;", "Lcom/disney/wdpro/zootopia_ui_lib/mailbox/ZootopiaMailBoxListFragment;", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ZootopiaUIComponent {
    void inject(ZootopiaMailBoxListActivity activity);

    void inject(ZootopiaMailBoxListFragment fragment);

    void inject(ZootopiaShareActivity activity);

    void inject(ZootopiaChooseTicketActivity activity);

    void inject(ZootopiaChooseTicketFragment fragment);

    void inject(ZootopiaWelcomePageVideoActivity activity);
}
