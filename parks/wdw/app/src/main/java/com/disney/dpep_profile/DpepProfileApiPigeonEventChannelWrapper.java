package com.disney.dpep_profile;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J \u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/dpep_profile/DpepProfileApiPigeonEventChannelWrapper;", "T", C4Constants.LogDomain.DEFAULT, "onListen", C4Constants.LogDomain.DEFAULT, "p0", "sink", "Lcom/disney/dpep_profile/PigeonEventSink;", "onCancel", "dpep_profile_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface DpepProfileApiPigeonEventChannelWrapper<T> {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DefaultImpls {
        @Deprecated
        public static <T> void onCancel(@NotNull DpepProfileApiPigeonEventChannelWrapper<T> dpepProfileApiPigeonEventChannelWrapper, @Nullable Object obj) {
            DpepProfileApiPigeonEventChannelWrapper.super.onCancel(obj);
        }

        @Deprecated
        public static <T> void onListen(@NotNull DpepProfileApiPigeonEventChannelWrapper<T> dpepProfileApiPigeonEventChannelWrapper, @Nullable Object obj, @NotNull PigeonEventSink<T> pigeonEventSink) {
            Intrinsics.checkNotNullParameter(pigeonEventSink, "sink");
            DpepProfileApiPigeonEventChannelWrapper.super.onListen(obj, pigeonEventSink);
        }
    }

    default void onCancel(@Nullable Object p0) {
    }

    default void onListen(@Nullable Object p0, @NotNull PigeonEventSink<T> sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
    }
}
