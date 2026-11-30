package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InitOptions.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/adobe/marketing/mobile/ConfigType;", "", "AppID", "Bundled", "FileInAssets", "FileInPath", "Lcom/adobe/marketing/mobile/ConfigType$AppID;", "Lcom/adobe/marketing/mobile/ConfigType$Bundled;", "Lcom/adobe/marketing/mobile/ConfigType$FileInAssets;", "Lcom/adobe/marketing/mobile/ConfigType$FileInPath;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface ConfigType {

    /* JADX INFO: compiled from: InitOptions.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/adobe/marketing/mobile/ConfigType$Bundled;", "Lcom/adobe/marketing/mobile/ConfigType;", "()V", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Bundled implements ConfigType {
        public static final int $stable = 0;
        public static final Bundled INSTANCE = new Bundled();

        private Bundled() {
        }
    }

    /* JADX INFO: compiled from: InitOptions.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/adobe/marketing/mobile/ConfigType$AppID;", "Lcom/adobe/marketing/mobile/ConfigType;", "appID", "", "(Ljava/lang/String;)V", "getAppID", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class AppID implements ConfigType {
        public static final int $stable = 0;
        private final String appID;

        public static /* synthetic */ AppID copy$default(AppID appID, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = appID.appID;
            }
            return appID.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAppID() {
            return this.appID;
        }

        public final AppID copy(String appID) {
            Intrinsics.checkNotNullParameter(appID, "appID");
            return new AppID(appID);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AppID) && Intrinsics.areEqual(this.appID, ((AppID) other).appID);
        }

        public int hashCode() {
            return this.appID.hashCode();
        }

        public String toString() {
            return "AppID(appID=" + this.appID + ')';
        }

        public AppID(String str) {
            Intrinsics.checkNotNullParameter(str, "appID");
            this.appID = str;
        }

        public final String getAppID() {
            return this.appID;
        }
    }

    /* JADX INFO: compiled from: InitOptions.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/adobe/marketing/mobile/ConfigType$FileInAssets;", "Lcom/adobe/marketing/mobile/ConfigType;", "filePath", "", "(Ljava/lang/String;)V", "getFilePath", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class FileInAssets implements ConfigType {
        public static final int $stable = 0;
        private final String filePath;

        public static /* synthetic */ FileInAssets copy$default(FileInAssets fileInAssets, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fileInAssets.filePath;
            }
            return fileInAssets.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFilePath() {
            return this.filePath;
        }

        public final FileInAssets copy(String filePath) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            return new FileInAssets(filePath);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FileInAssets) && Intrinsics.areEqual(this.filePath, ((FileInAssets) other).filePath);
        }

        public int hashCode() {
            return this.filePath.hashCode();
        }

        public String toString() {
            return "FileInAssets(filePath=" + this.filePath + ')';
        }

        public FileInAssets(String str) {
            Intrinsics.checkNotNullParameter(str, "filePath");
            this.filePath = str;
        }

        public final String getFilePath() {
            return this.filePath;
        }
    }

    /* JADX INFO: compiled from: InitOptions.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/adobe/marketing/mobile/ConfigType$FileInPath;", "Lcom/adobe/marketing/mobile/ConfigType;", "filePath", "", "(Ljava/lang/String;)V", "getFilePath", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class FileInPath implements ConfigType {
        public static final int $stable = 0;
        private final String filePath;

        public static /* synthetic */ FileInPath copy$default(FileInPath fileInPath, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fileInPath.filePath;
            }
            return fileInPath.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFilePath() {
            return this.filePath;
        }

        public final FileInPath copy(String filePath) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            return new FileInPath(filePath);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FileInPath) && Intrinsics.areEqual(this.filePath, ((FileInPath) other).filePath);
        }

        public int hashCode() {
            return this.filePath.hashCode();
        }

        public String toString() {
            return "FileInPath(filePath=" + this.filePath + ')';
        }

        public FileInPath(String str) {
            Intrinsics.checkNotNullParameter(str, "filePath");
            this.filePath = str;
        }

        public final String getFilePath() {
            return this.filePath;
        }
    }
}
