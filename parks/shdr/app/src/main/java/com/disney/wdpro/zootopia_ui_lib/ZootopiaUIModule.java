package com.disney.wdpro.zootopia_ui_lib;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.commons.di.CommonsModule;
import com.disney.wdpro.commons.viewmodels.ViewModelKey;
import com.disney.wdpro.zootopia_ui_lib.entrance.ZootopiaEntranceHelper;
import com.disney.wdpro.zootopia_ui_lib.entrance.ZootopiaEntranceHelperImpl;
import com.disney.wdpro.zootopia_ui_lib.http.ZootopiaApi;
import com.disney.wdpro.zootopia_ui_lib.http.ZootopiaApiImpl;
import com.disney.wdpro.zootopia_ui_lib.http.mailbox.ZootopiaMailboxApi;
import com.disney.wdpro.zootopia_ui_lib.http.mailbox.ZootopiaMailboxApiImpl;
import com.disney.wdpro.zootopia_ui_lib.http.task.ZootopiaTaskApi;
import com.disney.wdpro.zootopia_ui_lib.http.task.ZootopiaTaskApiImpl;
import com.disney.wdpro.zootopia_ui_lib.mailbox.vm.ZootopiaMailBoxViewModel;
import com.disney.wdpro.zootopia_ui_lib.share.vm.ZootopiaShareViewModel;
import com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketSharedViewModel;
import com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0014H\u0007J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u0017H\u0007J\u0010\u0010\u0018\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0019H\u0007J\u0010\u0010\u001a\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u001bH\u0007¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaUIModule;", "", "<init>", "()V", "provideZootopiaEntranceHelper", "Lcom/disney/wdpro/zootopia_ui_lib/entrance/ZootopiaEntranceHelper;", "entranceHelperImpl", "Lcom/disney/wdpro/zootopia_ui_lib/entrance/ZootopiaEntranceHelperImpl;", "provideZootopiaChooseTicketViewModel", "Landroidx/lifecycle/ViewModel;", "model", "Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/vm/ZootopiaChooseTicketViewModel;", "provideZootopiaChooseTicketShareViewModel", "Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/vm/ZootopiaChooseTicketSharedViewModel;", "providerZootopiaApi", "Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApi;", "api", "Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApiImpl;", "providerZootopiaMailBoxApi", "Lcom/disney/wdpro/zootopia_ui_lib/http/mailbox/ZootopiaMailboxApi;", "Lcom/disney/wdpro/zootopia_ui_lib/http/mailbox/ZootopiaMailboxApiImpl;", "providerZootopiaTaskApi", "Lcom/disney/wdpro/zootopia_ui_lib/http/task/ZootopiaTaskApi;", "Lcom/disney/wdpro/zootopia_ui_lib/http/task/ZootopiaTaskApiImpl;", "provideZootopiaMailboxViewModel", "Lcom/disney/wdpro/zootopia_ui_lib/mailbox/vm/ZootopiaMailBoxViewModel;", "provideZootopiaShareViewModel", "Lcom/disney/wdpro/zootopia_ui_lib/share/vm/ZootopiaShareViewModel;", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaUIModule {
    @ViewModelKey(ZootopiaChooseTicketSharedViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public final ViewModel provideZootopiaChooseTicketShareViewModel(ZootopiaChooseTicketSharedViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @ViewModelKey(ZootopiaChooseTicketViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public final ViewModel provideZootopiaChooseTicketViewModel(ZootopiaChooseTicketViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @Singleton
    public final ZootopiaEntranceHelper provideZootopiaEntranceHelper(ZootopiaEntranceHelperImpl entranceHelperImpl) {
        Intrinsics.checkNotNullParameter(entranceHelperImpl, "entranceHelperImpl");
        return entranceHelperImpl;
    }

    @ViewModelKey(ZootopiaMailBoxViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public final ViewModel provideZootopiaMailboxViewModel(ZootopiaMailBoxViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @ViewModelKey(ZootopiaShareViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public final ViewModel provideZootopiaShareViewModel(ZootopiaShareViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @Singleton
    public final ZootopiaApi providerZootopiaApi(ZootopiaApiImpl api) {
        Intrinsics.checkNotNullParameter(api, "api");
        return api;
    }

    @Singleton
    public final ZootopiaMailboxApi providerZootopiaMailBoxApi(ZootopiaMailboxApiImpl api) {
        Intrinsics.checkNotNullParameter(api, "api");
        return api;
    }

    @Singleton
    public final ZootopiaTaskApi providerZootopiaTaskApi(ZootopiaTaskApiImpl api) {
        Intrinsics.checkNotNullParameter(api, "api");
        return api;
    }
}
