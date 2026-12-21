package co.ujet.android.modulemanager.entrypoints.chat;

import java.util.HashMap;
import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J$\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001`\u0007H\u0016¨\u0006\b"}, d2 = {"Lco/ujet/android/modulemanager/entrypoints/chat/ChatMessage;", "", "toJson", "Lorg/json/JSONObject;", "toMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface ChatMessage {
    JSONObject toJson();

    HashMap<String, Object> toMap();

    /* JADX INFO: compiled from: ChatMessage.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
        public static HashMap<String, Object> toMap(ChatMessage chatMessage) {
            return new HashMap<>();
        }
    }
}
