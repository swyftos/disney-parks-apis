package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/ChatWithCastData;", "", "<init>", "()V", "chatWithCastFooterPrompt", "", "getChatWithCastFooterPrompt", "()Ljava/lang/String;", "setChatWithCastFooterPrompt", "(Ljava/lang/String;)V", "chatWithChatFooterCta", "getChatWithChatFooterCta", "setChatWithChatFooterCta", "chatWithFooterCtaDeepLink", "getChatWithFooterCtaDeepLink", "setChatWithFooterCtaDeepLink", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class ChatWithCastData {

    @NotNull
    public static final String KEY = "chatWithCast";

    @NotNull
    private String chatWithCastFooterPrompt = "";

    @NotNull
    private String chatWithChatFooterCta = "";

    @NotNull
    private String chatWithFooterCtaDeepLink = "";

    @NotNull
    public final String getChatWithCastFooterPrompt() {
        return this.chatWithCastFooterPrompt;
    }

    @NotNull
    public final String getChatWithChatFooterCta() {
        return this.chatWithChatFooterCta;
    }

    @NotNull
    public final String getChatWithFooterCtaDeepLink() {
        return this.chatWithFooterCtaDeepLink;
    }

    public final void setChatWithCastFooterPrompt(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.chatWithCastFooterPrompt = str;
    }

    public final void setChatWithChatFooterCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.chatWithChatFooterCta = str;
    }

    public final void setChatWithFooterCtaDeepLink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.chatWithFooterCtaDeepLink = str;
    }
}
