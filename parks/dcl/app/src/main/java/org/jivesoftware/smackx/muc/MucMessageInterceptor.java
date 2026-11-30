package org.jivesoftware.smackx.muc;

import org.jivesoftware.smack.packet.MessageBuilder;

/* JADX INFO: loaded from: classes7.dex */
public interface MucMessageInterceptor {
    void intercept(MessageBuilder messageBuilder, MultiUserChat multiUserChat);
}
