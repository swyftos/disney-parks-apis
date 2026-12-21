package co.ujet.android.modulemanager.common.ui;

import co.ujet.android.modulemanager.EntryPointFactory;
import co.ujet.android.modulemanager.common.ui.domain.ChatStyles;
import co.ujet.android.modulemanager.entrypoints.ui.UjetUI;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UjetStylesOptions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0002\r\u000eB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lco/ujet/android/modulemanager/common/ui/UjetStylesOptions;", "", "builder", "Lco/ujet/android/modulemanager/common/ui/UjetStylesOptions$Builder;", "(Lco/ujet/android/modulemanager/common/ui/UjetStylesOptions$Builder;)V", "chatQuickReplyButtonsStyle", "Lco/ujet/android/modulemanager/common/ui/UjetStylesOptions$Companion$QuickReplyButtonsStyle;", "getChatQuickReplyButtonsStyle", "()Lco/ujet/android/modulemanager/common/ui/UjetStylesOptions$Companion$QuickReplyButtonsStyle;", "chatStyles", "Lco/ujet/android/modulemanager/common/ui/domain/ChatStyles;", "getChatStyles", "()Lco/ujet/android/modulemanager/common/ui/domain/ChatStyles;", "Builder", "Companion", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class UjetStylesOptions {
    private final Companion.QuickReplyButtonsStyle chatQuickReplyButtonsStyle;
    private final ChatStyles chatStyles;

    public /* synthetic */ UjetStylesOptions(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    private UjetStylesOptions(Builder builder) {
        this.chatQuickReplyButtonsStyle = builder.getChatQuickReplyButtonsStyle();
        this.chatStyles = builder.getChatStyles();
    }

    public final Companion.QuickReplyButtonsStyle getChatQuickReplyButtonsStyle() {
        return this.chatQuickReplyButtonsStyle;
    }

    public final ChatStyles getChatStyles() {
        return this.chatStyles;
    }

    /* JADX INFO: compiled from: UjetStylesOptions.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u0012\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0015"}, d2 = {"Lco/ujet/android/modulemanager/common/ui/UjetStylesOptions$Builder;", "", "()V", "chatQuickReplyButtonsStyle", "Lco/ujet/android/modulemanager/common/ui/UjetStylesOptions$Companion$QuickReplyButtonsStyle;", "getChatQuickReplyButtonsStyle$module_manager_release", "()Lco/ujet/android/modulemanager/common/ui/UjetStylesOptions$Companion$QuickReplyButtonsStyle;", "setChatQuickReplyButtonsStyle$module_manager_release", "(Lco/ujet/android/modulemanager/common/ui/UjetStylesOptions$Companion$QuickReplyButtonsStyle;)V", "chatStyles", "Lco/ujet/android/modulemanager/common/ui/domain/ChatStyles;", "getChatStyles$module_manager_release", "()Lco/ujet/android/modulemanager/common/ui/domain/ChatStyles;", "setChatStyles$module_manager_release", "(Lco/ujet/android/modulemanager/common/ui/domain/ChatStyles;)V", "build", "Lco/ujet/android/modulemanager/common/ui/UjetStylesOptions;", "setChatQuickReplyButtonsStyle", "setChatStyles", "chatStylesJson", "", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Builder {
        private Companion.QuickReplyButtonsStyle chatQuickReplyButtonsStyle;
        private ChatStyles chatStyles;

        /* JADX INFO: renamed from: getChatQuickReplyButtonsStyle$module_manager_release, reason: from getter */
        public final Companion.QuickReplyButtonsStyle getChatQuickReplyButtonsStyle() {
            return this.chatQuickReplyButtonsStyle;
        }

        public final void setChatQuickReplyButtonsStyle$module_manager_release(Companion.QuickReplyButtonsStyle quickReplyButtonsStyle) {
            this.chatQuickReplyButtonsStyle = quickReplyButtonsStyle;
        }

        /* JADX INFO: renamed from: getChatStyles$module_manager_release, reason: from getter */
        public final ChatStyles getChatStyles() {
            return this.chatStyles;
        }

        public final void setChatStyles$module_manager_release(ChatStyles chatStyles) {
            this.chatStyles = chatStyles;
        }

        public final Builder setChatQuickReplyButtonsStyle(Companion.QuickReplyButtonsStyle chatQuickReplyButtonsStyle) {
            Intrinsics.checkNotNullParameter(chatQuickReplyButtonsStyle, "chatQuickReplyButtonsStyle");
            this.chatQuickReplyButtonsStyle = chatQuickReplyButtonsStyle;
            return this;
        }

        public final Builder setChatStyles(ChatStyles chatStyles) {
            Intrinsics.checkNotNullParameter(chatStyles, "chatStyles");
            this.chatStyles = chatStyles;
            return this;
        }

        public final Builder setChatStyles(String chatStylesJson) {
            this.chatStyles = ((UjetUI) EntryPointFactory.INSTANCE.provideEntryPoint(UjetUI.class)).buildChatStylesFromJson(chatStylesJson);
            return this;
        }

        public final UjetStylesOptions build() {
            return new UjetStylesOptions(this, null);
        }
    }
}
