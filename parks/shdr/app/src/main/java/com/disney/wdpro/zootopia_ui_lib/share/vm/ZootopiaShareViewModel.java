package com.disney.wdpro.zootopia_ui_lib.share.vm;

import android.app.Application;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager;
import com.disney.wdpro.zootopia_ui_lib.http.task.ZootopiaTaskApi;
import com.disney.wdpro.zootopia_ui_lib.model.requestparams.ZootopiaReportTaskRequestParams;
import com.disney.wdpro.zootopia_ui_lib.model.task.ZootopiaReportTaskResponse;
import com.disney.wdpro.zootopia_ui_lib.vm.ZootopiaBaseViewModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/share/vm/ZootopiaShareViewModel;", "Lcom/disney/wdpro/zootopia_ui_lib/vm/ZootopiaBaseViewModel;", "Lcom/disney/wdpro/zootopia_ui_lib/http/task/ZootopiaTaskApi;", "context", "Landroid/app/Application;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "apiClient", "zidInfoManager", "Lcom/disney/wdpro/zootopia_ui_lib/authentication/ZootopiaZidInfoManager;", "<init>", "(Landroid/app/Application;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/zootopia_ui_lib/http/task/ZootopiaTaskApi;Lcom/disney/wdpro/zootopia_ui_lib/authentication/ZootopiaZidInfoManager;)V", "reportTask", "", "taskId", "", "subTaskId", "subTaskType", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaShareViewModel extends ZootopiaBaseViewModel<ZootopiaTaskApi> {
    private final ZootopiaTaskApi apiClient;
    private final AuthenticationManager authenticationManager;
    private final Application context;
    private final ZootopiaZidInfoManager zidInfoManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public ZootopiaShareViewModel(Application context, AuthenticationManager authenticationManager, ZootopiaTaskApi apiClient, ZootopiaZidInfoManager zidInfoManager) {
        super(apiClient);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        Intrinsics.checkNotNullParameter(zidInfoManager, "zidInfoManager");
        this.context = context;
        this.authenticationManager = authenticationManager;
        this.apiClient = apiClient;
        this.zidInfoManager = zidInfoManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ZootopiaReportTaskResponse reportTask$lambda$0(ZootopiaShareViewModel zootopiaShareViewModel, String str, String str2, String str3, ZootopiaTaskApi it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.reportTask(new ZootopiaReportTaskRequestParams(null, null, str, str2, str3, zootopiaShareViewModel.authenticationManager.getUserSwid(), zootopiaShareViewModel.zidInfoManager.getZid(), null, 131, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reportTask$lambda$1(ZootopiaReportTaskResponse it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isSuccess()) {
            Intrinsics.areEqual(it.getData(), Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reportTask$lambda$2(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final void reportTask(final String taskId, final String subTaskId, final String subTaskType) {
        executeHttp(new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.share.vm.ZootopiaShareViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaShareViewModel.reportTask$lambda$0(this.f$0, taskId, subTaskId, subTaskType, (ZootopiaTaskApi) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.share.vm.ZootopiaShareViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaShareViewModel.reportTask$lambda$1((ZootopiaReportTaskResponse) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.share.vm.ZootopiaShareViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaShareViewModel.reportTask$lambda$2((Throwable) obj);
            }
        }, Boolean.FALSE);
    }
}
