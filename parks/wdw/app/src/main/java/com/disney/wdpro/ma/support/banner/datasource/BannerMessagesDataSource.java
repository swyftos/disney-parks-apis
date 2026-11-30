package com.disney.wdpro.ma.support.banner.datasource;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.ma.support.banner.BannerContent;
import com.disney.wdpro.ma.support.banner.BaseBannerMessageType;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Deprecated(message = "Since this is a data source which could obtain content from a source that can block the UI thread, it will be deprecated in favorof a more explicit api that states such behavior.", replaceWith = @ReplaceWith(expression = "MASuspendingBannerMessagesDataSource", imports = {"import com.disney.wdpro.ma.support.banner.MASuspendingBannerMessagesDataSource"}))
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;", "MessageType", "Lcom/disney/wdpro/ma/support/banner/BaseBannerMessageType;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getBannerContentForMessageType", "Lcom/disney/wdpro/ma/support/banner/BannerContent;", "errorType", "(Lcom/disney/wdpro/ma/support/banner/BaseBannerMessageType;)Lcom/disney/wdpro/ma/support/banner/BannerContent;", "ma-banner_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BannerMessagesDataSource<MessageType extends BaseBannerMessageType> {
    @NotNull
    BannerContent getBannerContentForMessageType(@NotNull MessageType errorType);
}
