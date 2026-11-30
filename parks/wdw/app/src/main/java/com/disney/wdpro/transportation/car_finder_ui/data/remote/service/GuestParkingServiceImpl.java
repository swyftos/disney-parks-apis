package com.disney.wdpro.transportation.car_finder_ui.data.remote.service;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.j;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.GuestParkingModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\nH\u0016¢\u0006\u0004\b\u0012\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/data/remote/service/GuestParkingServiceImpl;", "Lcom/disney/wdpro/transportation/car_finder_ui/data/remote/service/GuestParkingService;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authManager", "Lcom/disney/wdpro/httpclient/x;", "client", "Lcom/disney/wdpro/transportation/car_finder_ui/data/remote/service/GuestParkingEnvironment;", "environment", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/httpclient/x;Lcom/disney/wdpro/transportation/car_finder_ui/data/remote/service/GuestParkingEnvironment;)V", "Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;", "fetchAsync", "()Lkotlinx/coroutines/w0;", "guestParkingModel", "", "updateAsync", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;)Lkotlinx/coroutines/w0;", "deleteAsync", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/httpclient/x;", "Lcom/disney/wdpro/transportation/car_finder_ui/data/remote/service/GuestParkingEnvironment;", "Companion", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
@Instrumented
public final class GuestParkingServiceImpl implements GuestParkingService {

    @NotNull
    public static final String API_PATH = "guest-parking-details";

    @NotNull
    private static final String REQUEST_HEADER_CONTENT_LANG = "x-disney-content-lang";

    @NotNull
    private static final String REQUEST_HEADER_CONTENT_LANG_VAL = "en-us";

    @NotNull
    private static final String REQUEST_HEADER_SWID = "swid";

    @NotNull
    private static final String REQUEST_HEADER_UI = "x-disney-ui";

    @NotNull
    private static final String REQUEST_HEADER_UI_VALUE = "App";

    @NotNull
    private final AuthenticationManager authManager;

    @NotNull
    private final x client;

    @NotNull
    private final GuestParkingEnvironment environment;

    @Inject
    public GuestParkingServiceImpl(@NotNull AuthenticationManager authenticationManager, @NotNull x xVar, @NotNull GuestParkingEnvironment guestParkingEnvironment) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authManager");
        Intrinsics.checkNotNullParameter(xVar, "client");
        Intrinsics.checkNotNullParameter(guestParkingEnvironment, "environment");
        this.authManager = authenticationManager;
        this.client = xVar;
        this.environment = guestParkingEnvironment;
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.data.remote.service.GuestParkingService
    @NotNull
    public w0<Integer> deleteAsync() {
        return z.a(Integer.valueOf(x.a.d(this.client.b(this.environment.getGuestParkingApiUrl(), GuestParkingModel.class), (List) null, 1, (Object) null).f(API_PATH).t(REQUEST_HEADER_CONTENT_LANG, REQUEST_HEADER_CONTENT_LANG_VAL).t(REQUEST_HEADER_UI, REQUEST_HEADER_UI_VALUE).t("swid", this.authManager.getUserSwid()).m().d().y(new h.a()).i().d()));
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.data.remote.service.GuestParkingService
    @NotNull
    public w0<GuestParkingModel> fetchAsync() {
        return z.a(x.a.d(this.client.c(this.environment.getGuestParkingApiUrl(), GuestParkingModel.class), (List) null, 1, (Object) null).f(API_PATH).t(REQUEST_HEADER_CONTENT_LANG, REQUEST_HEADER_CONTENT_LANG_VAL).t(REQUEST_HEADER_UI, REQUEST_HEADER_UI_VALUE).t("swid", this.authManager.getUserSwid()).m().d().y(new h.a()).i().c());
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.data.remote.service.GuestParkingService
    @NotNull
    public w0<Integer> updateAsync(@Nullable GuestParkingModel guestParkingModel) {
        h.a aVar = new h.a();
        Gson gsonCreate = new j.b().b().create();
        return z.a(Integer.valueOf(x.a.d(this.client.d(this.environment.getGuestParkingApiUrl(), GuestParkingModel.class), (List) null, 1, (Object) null).f(API_PATH).t(REQUEST_HEADER_CONTENT_LANG, REQUEST_HEADER_CONTENT_LANG_VAL).t(REQUEST_HEADER_UI, REQUEST_HEADER_UI_VALUE).t("swid", this.authManager.getUserSwid()).m().p(gsonCreate == null ? gsonCreate.toJson(guestParkingModel) : GsonInstrumentation.toJson(gsonCreate, guestParkingModel)).d().y(aVar).i().d()));
    }
}
