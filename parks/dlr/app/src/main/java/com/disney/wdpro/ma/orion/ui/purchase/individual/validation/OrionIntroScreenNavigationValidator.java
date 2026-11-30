package com.disney.wdpro.ma.orion.ui.purchase.individual.validation;

import com.disney.wdpro.ma.support.core.versions.MAVersionStringProcessor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/individual/validation/OrionIntroScreenNavigationValidator;", "Lcom/disney/wdpro/ma/support/core/versions/MAVersionStringProcessor;", "hasSeen", "", "markAsSeen", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionIntroScreenNavigationValidator extends MAVersionStringProcessor {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        @NotNull
        public static MAVersionStringProcessor.MAVersionStringResult compareWith(@NotNull OrionIntroScreenNavigationValidator orionIntroScreenNavigationValidator, @NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "$receiver");
            Intrinsics.checkNotNullParameter(str2, "other");
            return OrionIntroScreenNavigationValidator.super.compareWith(str, str2);
        }
    }

    boolean hasSeen();

    void markAsSeen();
}
