package com.salesforce.android.smi.remote.internal.adapters;

import com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity;
import com.squareup.moshi.f;
import com.squareup.moshi.y;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¨\u0006\t"}, d2 = {"Lcom/salesforce/android/smi/remote/internal/adapters/URLAdapter;", "", "<init>", "()V", "toJson", "", ItineraryHybridActivity.URL_PARAM, "Ljava/net/URL;", "fromJson", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class URLAdapter {
    @f
    @NotNull
    public final URL fromJson(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, ItineraryHybridActivity.URL_PARAM);
        return new URL(url);
    }

    @y
    @NotNull
    public final String toJson(@NotNull URL url) {
        Intrinsics.checkNotNullParameter(url, ItineraryHybridActivity.URL_PARAM);
        String string = url.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
