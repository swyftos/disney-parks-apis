package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fx0 implements LensesComponent.RemoteApiService {
    public final /* synthetic */ LensesComponent.RemoteApiService a;
    public final /* synthetic */ LensesComponent.RemoteApiService b;
    public final /* synthetic */ x61 c;

    public fx0(LensesComponent.RemoteApiService remoteApiService, x61 x61Var) {
        this.b = remoteApiService;
        this.c = x61Var;
        this.a = remoteApiService;
    }

    public static final void a(Consumer consumer, x61 x61Var, LensesComponent.RemoteApiService.Response response) {
        vc0.j(consumer, "$onResponse");
        vc0.j(x61Var, "this$0");
        try {
            consumer.accept(response);
        } finally {
            gn4 gn4Var = x61Var.c;
            String lowerCase = response.getStatus().name().toLowerCase(Locale.ROOT);
            vc0.i(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            gn4Var.c("lens.remote_api.response.count.".concat(lowerCase));
        }
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.RemoteApiService, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.RemoteApiService
    public final LensesComponent.RemoteApiService.Call process(LensesComponent.RemoteApiService.Request request, final Consumer consumer) {
        vc0.j(request, "request");
        vc0.j(consumer, "onResponse");
        try {
            LensesComponent.RemoteApiService remoteApiService = this.b;
            final x61 x61Var = this.c;
            return remoteApiService.process(request, new Consumer() { // from class: com.snap.camerakit.internal.ex0
                public final void accept(Object obj) {
                    fx0.a(consumer, x61Var, (LensesComponent.RemoteApiService.Response) obj);
                }
            });
        } finally {
            this.c.c.c("lens.remote_api.request.count");
        }
    }

    public final String toString() {
        return "MetricsReportingRemoteApiServiceFactory$createFor." + this.b;
    }
}
