package com.go.disney.disneycruise.dcl_vga.util;

import co.ujet.android.modulemanager.common.ui.domain.AgentMessageStyle;
import co.ujet.android.modulemanager.common.ui.domain.BackButtonStyle;
import co.ujet.android.modulemanager.common.ui.domain.BorderStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatActionsMenuStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatHeaderStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatInputBarStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatInputFieldStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatStyles;
import co.ujet.android.modulemanager.common.ui.domain.ConsumerMessageStyle;
import co.ujet.android.modulemanager.common.ui.domain.ContentCardStyle;
import co.ujet.android.modulemanager.common.ui.domain.DividerStyle;
import co.ujet.android.modulemanager.common.ui.domain.EndButtonStyle;
import co.ujet.android.modulemanager.common.ui.domain.FontStyle;
import co.ujet.android.modulemanager.common.ui.domain.FormCardStyle;
import co.ujet.android.modulemanager.common.ui.domain.IconStyle;
import co.ujet.android.modulemanager.common.ui.domain.PostSessionStyle;
import co.ujet.android.modulemanager.common.ui.domain.SendButtonStyle;
import co.ujet.android.modulemanager.common.ui.domain.SystemMessageStyle;
import co.ujet.android.modulemanager.common.ui.domain.TimeStampStyle;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: VirtualAssistantUISettings.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/go/disney/disneycruise/dcl_vga/util/VirtualAssistantUISettings;", "", "<init>", "()V", "Lco/ujet/android/modulemanager/common/ui/domain/ChatStyles;", "getChatStyles", "()Lco/ujet/android/modulemanager/common/ui/domain/ChatStyles;", "dcl-vga_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class VirtualAssistantUISettings {
    public static final VirtualAssistantUISettings INSTANCE = new VirtualAssistantUISettings();

    private VirtualAssistantUISettings() {
    }

    public final ChatStyles getChatStyles() {
        Boolean bool = Boolean.FALSE;
        return new ChatStyles((BackButtonStyle) null, new ChatHeaderStyle((String) null, (FontStyle) null, bool, bool, (DividerStyle) null, 19, (DefaultConstructorMarker) null), new EndButtonStyle(bool, (FontStyle) null, 2, (DefaultConstructorMarker) null), (SystemMessageStyle) null, new TimeStampStyle(new FontStyle("@color/timestamp_color", (String) null, (String) null, 14, 6, (DefaultConstructorMarker) null)), new AgentMessageStyle("@color/snowball_grey_chrome", "4", (BorderStyle) null, new FontStyle("@color/snowball_blue_native", (String) null, "@font/inspire_tdwc", 16, 2, (DefaultConstructorMarker) null), new IconStyle(false, (String) null, (Integer) null, (String) null, 14, (DefaultConstructorMarker) null), 4, (DefaultConstructorMarker) null), new ConsumerMessageStyle("@color/luxlite_hover_teal", "4", (BorderStyle) null, new FontStyle("@color/white", (String) null, "@font/inspire_tdwc", 16, 2, (DefaultConstructorMarker) null), new IconStyle(false, (String) null, (Integer) null, (String) null, 14, (DefaultConstructorMarker) null), 4, (DefaultConstructorMarker) null), new ChatInputBarStyle("@color/white", new ChatInputFieldStyle("4", (String) null, "Write a message...", new FontStyle("@color/timestamp_color", (String) null, (String) null, 16, 6, (DefaultConstructorMarker) null), new BorderStyle("@color/luxlite_message_grey", 1), 2, (DefaultConstructorMarker) null), new BorderStyle("@color/luxlite_message_grey", 1), (IconStyle) null, new IconStyle(false, (String) null, (Integer) null, (String) null, 14, (DefaultConstructorMarker) null), new SendButtonStyle(Boolean.TRUE, "@drawable/ic_chatbot_close_button", (String) null, 4, (DefaultConstructorMarker) null), 8, (DefaultConstructorMarker) null), (ChatActionsMenuStyle) null, (ContentCardStyle) null, (FormCardStyle) null, (PostSessionStyle) null, 3849, (DefaultConstructorMarker) null);
    }
}
