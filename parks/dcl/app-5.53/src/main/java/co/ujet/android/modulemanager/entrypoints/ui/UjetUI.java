package co.ujet.android.modulemanager.entrypoints.ui;

import co.ujet.android.modulemanager.common.ui.domain.ChatStyles;
import kotlin.Metadata;

/* JADX INFO: compiled from: UjetUI.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0007"}, d2 = {"Lco/ujet/android/modulemanager/entrypoints/ui/UjetUI;", "", "buildChatStylesFromJson", "Lco/ujet/android/modulemanager/common/ui/domain/ChatStyles;", "chatStylesJson", "", "Companion", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface UjetUI {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    ChatStyles buildChatStylesFromJson(String chatStylesJson);

    /* JADX INFO: compiled from: UjetUI.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lco/ujet/android/modulemanager/entrypoints/ui/UjetUI$Companion;", "", "()V", "defaultImplementation", "Lco/ujet/android/modulemanager/entrypoints/ui/UjetUI;", "getDefaultImplementation", "()Lco/ujet/android/modulemanager/entrypoints/ui/UjetUI;", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final UjetUI defaultImplementation = new UjetUI() { // from class: co.ujet.android.modulemanager.entrypoints.ui.UjetUI$Companion$defaultImplementation$1
            @Override // co.ujet.android.modulemanager.entrypoints.ui.UjetUI
            public ChatStyles buildChatStylesFromJson(String chatStylesJson) {
                return null;
            }
        };

        private Companion() {
        }

        public final UjetUI getDefaultImplementation() {
            return defaultImplementation;
        }
    }
}
