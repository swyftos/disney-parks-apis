package com.disney.wdpro.ma.support.couchbase.extensions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/extensions/MACouchbaseStringExtensions;", "", "replacePlurals", "", "qty", "", "template", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MACouchbaseStringExtensions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        @NotNull
        public static String replacePlurals(@NotNull MACouchbaseStringExtensions mACouchbaseStringExtensions, @NotNull String str, int i, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "$receiver");
            Intrinsics.checkNotNullParameter(str2, "template");
            return MACouchbaseStringExtensions.super.replacePlurals(str, i, str2);
        }
    }

    static /* synthetic */ String replacePlurals$default(MACouchbaseStringExtensions mACouchbaseStringExtensions, String str, int i, String str2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: replacePlurals");
        }
        if ((i2 & 2) != 0) {
            str2 = "{plural}";
        }
        return mACouchbaseStringExtensions.replacePlurals(str, i, str2);
    }

    @NotNull
    default String replacePlurals(@NotNull String str, int i, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str2, "template");
        return StringsKt.replace$default(str, str2, i > 1 ? "s" : "", false, 4, (Object) null);
    }
}
