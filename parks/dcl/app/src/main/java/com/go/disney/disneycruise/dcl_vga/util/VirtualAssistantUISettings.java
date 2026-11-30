package com.go.disney.disneycruise.dcl_vga.util;

import co.ujet.android.modulemanager.common.ui.domain.AgentMessageStyle;
import co.ujet.android.modulemanager.common.ui.domain.BorderStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatHeaderStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatInputBarStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatInputFieldStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatStyles;
import co.ujet.android.modulemanager.common.ui.domain.ConsumerMessageStyle;
import co.ujet.android.modulemanager.common.ui.domain.EndButtonStyle;
import co.ujet.android.modulemanager.common.ui.domain.FontStyle;
import co.ujet.android.modulemanager.common.ui.domain.IconStyle;
import co.ujet.android.modulemanager.common.ui.domain.SendButtonStyle;
import co.ujet.android.modulemanager.common.ui.domain.TimeStampStyle;
import kotlin.Metadata;

/* JADX INFO: compiled from: VirtualAssistantUISettings.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/go/disney/disneycruise/dcl_vga/util/VirtualAssistantUISettings;", "", "<init>", "()V", "Lco/ujet/android/modulemanager/common/ui/domain/ChatStyles;", "getChatStyles", "()Lco/ujet/android/modulemanager/common/ui/domain/ChatStyles;", "dcl-vga_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VirtualAssistantUISettings {
    public static final VirtualAssistantUISettings INSTANCE = new VirtualAssistantUISettings();

    private VirtualAssistantUISettings() {
    }

    public final ChatStyles getChatStyles() {
        Boolean bool = Boolean.FALSE;
        return new ChatStyles(null, new ChatHeaderStyle(null, null, bool, bool, null, 19, null), new EndButtonStyle(bool, null, 2, null), null, new TimeStampStyle(new FontStyle("@color/timestamp_color", null, null, 14, 6, null)), new AgentMessageStyle("@color/snowball_grey_chrome", "4", null, new FontStyle("@color/snowball_blue_native", null, "@font/inspire_tdwc", 16, 2, null), new IconStyle(false, null, null, null, 14, null), 4, null), new ConsumerMessageStyle("@color/luxlite_hover_teal", "4", null, new FontStyle("@color/white", null, "@font/inspire_tdwc", 16, 2, null), new IconStyle(false, null, null, null, 14, null), 4, null), new ChatInputBarStyle("@color/white", new ChatInputFieldStyle("4", null, "Write a message...", new FontStyle("@color/timestamp_color", null, null, 16, 6, null), new BorderStyle("@color/luxlite_message_grey", 1), 2, null), new BorderStyle("@color/luxlite_message_grey", 1), null, new IconStyle(false, null, null, null, 14, null), new SendButtonStyle(Boolean.TRUE, "@drawable/ic_chatbot_close_button", null, 4, null), 8, null), null, null, null, null, 3849, null);
    }
}
