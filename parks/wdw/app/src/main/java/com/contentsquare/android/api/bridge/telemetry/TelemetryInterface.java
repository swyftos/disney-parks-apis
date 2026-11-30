package com.contentsquare.android.api.bridge.telemetry;

import ak.nc;
import ak.tg;
import android.app.Application;
import com.contentsquare.android.internal.core.telemetry.event.ApiUsageEvent;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tj.a;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u001d\u0010\n\u001a\u00020\u0004\"\b\b\u0000\u0010\u000b*\u00020\u00012\u0006\u0010\f\u001a\u0002H\u000b¢\u0006\u0002\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u0004\"\b\b\u0000\u0010\u000b*\u00020\u00012\u0006\u0010\f\u001a\u0002H\u000b¢\u0006\u0002\u0010\rJ\u001d\u0010\u000f\u001a\u00020\u0004\"\b\b\u0000\u0010\u000b*\u00020\u00012\u0006\u0010\f\u001a\u0002H\u000b¢\u0006\u0002\u0010\rJ%\u0010\u0010\u001a\u00020\u0004\"\b\b\u0000\u0010\u000b*\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\f\u001a\u0002H\u000b¢\u0006\u0002\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u0004\"\b\b\u0000\u0010\u000b*\u00020\u00012\u0006\u0010\f\u001a\u0002H\u000bH\u0007¢\u0006\u0002\u0010\rJ\u001f\u0010\u0014\u001a\u00020\u0004\"\b\b\u0000\u0010\u000b*\u00020\u00012\u0006\u0010\f\u001a\u0002H\u000bH\u0007¢\u0006\u0002\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/contentsquare/android/api/bridge/telemetry/TelemetryInterface;", ResidentOffersDataFactory.EMPTY_STRING, "()V", "collectApiCall", ResidentOffersDataFactory.EMPTY_STRING, "apiName", ResidentOffersDataFactory.EMPTY_STRING, "notifyPAisStarted", "application", "Landroid/app/Application;", "setXPFBridgeVersion", "T", "value", "(Ljava/lang/Object;)V", "setXPFType", "setXPFVersion", "telemetryCollect", "name", "(Ljava/lang/String;Ljava/lang/Object;)V", "telemetrySetXPFType", "telemetrySetXPFVersion", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TelemetryInterface {
    public final void collectApiCall(@NotNull String apiName) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        nc ncVarK = a.a.k();
        if (ncVarK != null) {
            String str = "custom." + apiName;
            Intrinsics.checkNotNullParameter(str, "name");
            ncVarK.e.a(new ApiUsageEvent(str, 1L));
        }
    }

    public final void notifyPAisStarted(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        a.a.m(application);
    }

    public final <T> void setXPFBridgeVersion(@NotNull T value) {
        Intrinsics.checkNotNullParameter(value, "value");
        nc ncVarK = a.a.k();
        if (ncVarK != null) {
            ncVarK.d("xpf_bridge_version", value);
        }
        tg.c = value.toString();
    }

    public final <T> void setXPFType(@NotNull T value) {
        Intrinsics.checkNotNullParameter(value, "value");
        nc ncVarK = a.a.k();
        if (ncVarK != null) {
            ncVarK.d("xpf_type", value);
        }
        tg.a = value.toString();
    }

    public final <T> void setXPFVersion(@NotNull T value) {
        Intrinsics.checkNotNullParameter(value, "value");
        nc ncVarK = a.a.k();
        if (ncVarK != null) {
            ncVarK.d("xpf_version", value);
        }
        tg.b = value.toString();
    }

    public final <T> void telemetryCollect(@NotNull String name, @NotNull T value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        nc ncVarK = a.a.k();
        if (ncVarK != null) {
            ncVarK.d("custom." + name, value);
        }
    }

    @Deprecated(message = "This function is deprecated and will be removed in future releases. Use [setXPFType] instead.", replaceWith = @ReplaceWith(expression = "setXPFType(value)", imports = {}))
    public final <T> void telemetrySetXPFType(@NotNull T value) {
        Intrinsics.checkNotNullParameter(value, "value");
        nc ncVarK = a.a.k();
        if (ncVarK != null) {
            ncVarK.d("xpf_type", value);
        }
    }

    @Deprecated(message = "This function is deprecated and will be removed in future releases. Use [setXPFVersion] instead.", replaceWith = @ReplaceWith(expression = "setXPFVersion(value)", imports = {}))
    public final <T> void telemetrySetXPFVersion(@NotNull T value) {
        Intrinsics.checkNotNullParameter(value, "value");
        nc ncVarK = a.a.k();
        if (ncVarK != null) {
            ncVarK.d("xpf_version", value);
        }
    }
}
