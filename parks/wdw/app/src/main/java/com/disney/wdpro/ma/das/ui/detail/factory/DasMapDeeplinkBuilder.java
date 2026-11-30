package com.disney.wdpro.ma.das.ui.detail.factory;

import com.disney.wdpro.ma.support.core.extensions.StringExtensionsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/factory/DasMapDeeplinkBuilder;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "build", _UrlKt.FRAGMENT_ENCODE_SET, "facilityId", "facilityType", "Companion", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasMapDeeplinkBuilder {
    public static final int $stable = 0;

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    public static final String FINDER_BASE_URL = "hkdl://finder/findonmap";

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/factory/DasMapDeeplinkBuilder$Companion;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "FINDER_BASE_URL", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Inject
    public DasMapDeeplinkBuilder() {
    }

    @NotNull
    public final String build(@NotNull String facilityId, @NotNull String facilityType) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityType, "facilityType");
        return "hkdl://finder/findonmap?facilityId=" + StringExtensionsKt.appendIfNotPresent(facilityId, ";entityType=" + facilityType);
    }
}
