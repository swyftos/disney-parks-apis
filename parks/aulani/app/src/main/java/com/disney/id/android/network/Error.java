package com.disney.id.android.network;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OrchestrationResponse.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/disney/id/android/network/Error;", "", MessagingConstants.Inbox.UIKeys.MESSAGE, "", "locations", "", "Lcom/disney/id/android/network/Location;", "path", "extensions", "Lcom/disney/id/android/network/ErrorExtensions;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/disney/id/android/network/ErrorExtensions;)V", "getMessage", "()Ljava/lang/String;", "getLocations", "()Ljava/util/List;", "getPath", "getExtensions", "()Lcom/disney/id/android/network/ErrorExtensions;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class Error {
    public static final int $stable = 8;
    private final ErrorExtensions extensions;
    private final List<Location> locations;
    private final String message;
    private final List<String> path;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Error copy$default(Error error, String str, List list, List list2, ErrorExtensions errorExtensions, int i, Object obj) {
        if ((i & 1) != 0) {
            str = error.message;
        }
        if ((i & 2) != 0) {
            list = error.locations;
        }
        if ((i & 4) != 0) {
            list2 = error.path;
        }
        if ((i & 8) != 0) {
            errorExtensions = error.extensions;
        }
        return error.copy(str, list, list2, errorExtensions);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final List<Location> component2() {
        return this.locations;
    }

    public final List<String> component3() {
        return this.path;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ErrorExtensions getExtensions() {
        return this.extensions;
    }

    public final Error copy(String message, List<Location> locations, List<String> path, ErrorExtensions extensions) {
        return new Error(message, locations, path, extensions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Error)) {
            return false;
        }
        Error error = (Error) other;
        return Intrinsics.areEqual(this.message, error.message) && Intrinsics.areEqual(this.locations, error.locations) && Intrinsics.areEqual(this.path, error.path) && Intrinsics.areEqual(this.extensions, error.extensions);
    }

    public int hashCode() {
        String str = this.message;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Location> list = this.locations;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.path;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        ErrorExtensions errorExtensions = this.extensions;
        return iHashCode3 + (errorExtensions != null ? errorExtensions.hashCode() : 0);
    }

    public String toString() {
        return "Error(message=" + this.message + ", locations=" + this.locations + ", path=" + this.path + ", extensions=" + this.extensions + ")";
    }

    public Error(String str, List<Location> list, List<String> list2, ErrorExtensions errorExtensions) {
        this.message = str;
        this.locations = list;
        this.path = list2;
        this.extensions = errorExtensions;
    }

    public final String getMessage() {
        return this.message;
    }

    public final List<Location> getLocations() {
        return this.locations;
    }

    public final List<String> getPath() {
        return this.path;
    }

    public final ErrorExtensions getExtensions() {
        return this.extensions;
    }
}
