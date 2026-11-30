package com.disney.wdpro.ma.orion.ui.di;

import android.content.Context;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorMessage;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorMessageContentRepository;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorMessageContentRepositoryImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0001¢\u0006\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/di/OrionErrorBannerDependenciesModule;", "", "<init>", "()V", "provideDefaultErrorMessage", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorMessage;", "context", "Landroid/content/Context;", "provideDefaultErrorMessage$orion_ui_release", "provideErrorBannersContentRepository", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorMessageContentRepository;", "errorMessagesContent", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorMessageContentRepositoryImpl;", "provideErrorBannersContentRepository$orion_ui_release", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionErrorBannerDependenciesModule {
    public static final int $stable = 0;

    @NotNull
    public final OrionErrorMessage provideDefaultErrorMessage$orion_ui_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new OrionErrorMessage(null, context.getString(R.string.orion_general_something_went_wrong));
    }

    @NotNull
    public final OrionErrorMessageContentRepository provideErrorBannersContentRepository$orion_ui_release(@NotNull OrionErrorMessageContentRepositoryImpl errorMessagesContent) {
        Intrinsics.checkNotNullParameter(errorMessagesContent, "errorMessagesContent");
        return errorMessagesContent;
    }
}
