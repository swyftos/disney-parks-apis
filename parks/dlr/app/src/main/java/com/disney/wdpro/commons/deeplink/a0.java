package com.disney.wdpro.commons.deeplink;

import android.net.Uri;
import com.disney.wdpro.aligator.NavigationEntry;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/a0;", "", "Landroid/net/Uri;", "uri", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getNavigationEntry", "(Landroid/net/Uri;)Lcom/disney/wdpro/aligator/NavigationEntry;", "getNavigationEntryForHostOnly", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a0 {
    @Nullable
    NavigationEntry<?> getNavigationEntry(@NotNull Uri uri);

    @Nullable
    default NavigationEntry<?> getNavigationEntryForHostOnly(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return getNavigationEntry(uri);
    }
}
