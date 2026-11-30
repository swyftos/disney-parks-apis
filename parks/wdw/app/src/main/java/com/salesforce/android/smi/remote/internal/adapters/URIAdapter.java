package com.salesforce.android.smi.remote.internal.adapters;

import android.net.Uri;
import com.squareup.moshi.FromJson;
import com.squareup.moshi.ToJson;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¨\u0006\t"}, d2 = {"Lcom/salesforce/android/smi/remote/internal/adapters/URIAdapter;", "", "<init>", "()V", "toJson", "", "uri", "Landroid/net/Uri;", "fromJson", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nURIAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 URIAdapter.kt\ncom/salesforce/android/smi/remote/internal/adapters/URIAdapter\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,15:1\n29#2:16\n*S KotlinDebug\n*F\n+ 1 URIAdapter.kt\ncom/salesforce/android/smi/remote/internal/adapters/URIAdapter\n*L\n13#1:16\n*E\n"})
public final class URIAdapter {
    @FromJson
    @NotNull
    public final Uri fromJson(@NotNull String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return Uri.parse(uri);
    }

    @ToJson
    @NotNull
    public final String toJson(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
