package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/support/acp/model/HarmonyResource;", "Ljava/io/Serializable;", "<init>", "()V", "KeyType", "LanguageType", "ResourceModel", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HarmonyResource implements Serializable {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/support/acp/model/HarmonyResource$KeyType;", "", "keyName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKeyName", "()Ljava/lang/String;", "LOADING_ANIMATION", "RESULT_ANIMATION", "RESULT_HEADER_IMAGE", "RESULT_BACKGROUND_IMAGE", "HISTORY_BACKGROUND_IMAGE", "SHARE_IMAGE", "WALLPAPER_BG_IMAGE", "CONFIRM_BG_IMAGE", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum KeyType {
        LOADING_ANIMATION("loading_animation"),
        RESULT_ANIMATION("result_animation"),
        RESULT_HEADER_IMAGE("result_header"),
        RESULT_BACKGROUND_IMAGE("result_background"),
        HISTORY_BACKGROUND_IMAGE("history_background"),
        SHARE_IMAGE("share_image"),
        WALLPAPER_BG_IMAGE("wallpaper_bg_image"),
        CONFIRM_BG_IMAGE("confirm_bg_image");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String keyName;

        KeyType(String str) {
            this.keyName = str;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final String getKeyName() {
            return this.keyName;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/support/acp/model/HarmonyResource$LanguageType;", "", "language", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", HybridActionConstants.ACTION_GET_LANGUAGE, "()Ljava/lang/String;", "ZH", "EN", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum LanguageType {
        ZH("zh"),
        EN("en");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String language;

        LanguageType(String str) {
            this.language = str;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final String getLanguage() {
            return this.language;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/support/acp/model/HarmonyResource$ResourceModel;", "Ljava/io/Serializable;", "<init>", "()V", ConfigurationName.KEY, "Lcom/disney/wdpro/support/acp/model/HarmonyResource$KeyType;", "getKey", "()Lcom/disney/wdpro/support/acp/model/HarmonyResource$KeyType;", "setKey", "(Lcom/disney/wdpro/support/acp/model/HarmonyResource$KeyType;)V", UIProperty.action_value, "", "getValue", "()Ljava/lang/String;", "setValue", "(Ljava/lang/String;)V", "localPath", "getLocalPath", "setLocalPath", "fileName", "getFileName", "setFileName", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ResourceModel implements Serializable {
        private String fileName;
        private KeyType key;
        private String localPath;
        private String value;

        public final String getFileName() {
            return this.fileName;
        }

        public final KeyType getKey() {
            return this.key;
        }

        public final String getLocalPath() {
            return this.localPath;
        }

        public final String getValue() {
            return this.value;
        }

        public final void setFileName(String str) {
            this.fileName = str;
        }

        public final void setKey(KeyType keyType) {
            this.key = keyType;
        }

        public final void setLocalPath(String str) {
            this.localPath = str;
        }

        public final void setValue(String str) {
            this.value = str;
        }
    }
}
