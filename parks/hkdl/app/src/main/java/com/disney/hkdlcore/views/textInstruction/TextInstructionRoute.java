package com.disney.hkdlcore.views.textInstruction;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.views.bases.route.IRoute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/hkdlcore/views/textInstruction/TextInstructionRoute;", "Lcom/disney/hkdlcore/views/bases/route/IRoute;", "title", C4Constants.LogDomain.DEFAULT, "contentUrl", "maintenanceDomain", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getContentUrl", "getMaintenanceDomain", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class TextInstructionRoute implements IRoute {
    public static final int $stable = 0;
    private final String contentUrl;
    private final String maintenanceDomain;
    private final String title;

    public TextInstructionRoute(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "contentUrl");
        this.title = str;
        this.contentUrl = str2;
        this.maintenanceDomain = str3;
    }

    public static /* synthetic */ TextInstructionRoute copy$default(TextInstructionRoute textInstructionRoute, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = textInstructionRoute.title;
        }
        if ((i & 2) != 0) {
            str2 = textInstructionRoute.contentUrl;
        }
        if ((i & 4) != 0) {
            str3 = textInstructionRoute.maintenanceDomain;
        }
        return textInstructionRoute.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContentUrl() {
        return this.contentUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMaintenanceDomain() {
        return this.maintenanceDomain;
    }

    public final TextInstructionRoute copy(String title, String contentUrl, String maintenanceDomain) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(contentUrl, "contentUrl");
        return new TextInstructionRoute(title, contentUrl, maintenanceDomain);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextInstructionRoute)) {
            return false;
        }
        TextInstructionRoute textInstructionRoute = (TextInstructionRoute) other;
        return Intrinsics.areEqual(this.title, textInstructionRoute.title) && Intrinsics.areEqual(this.contentUrl, textInstructionRoute.contentUrl) && Intrinsics.areEqual(this.maintenanceDomain, textInstructionRoute.maintenanceDomain);
    }

    public final String getContentUrl() {
        return this.contentUrl;
    }

    public final String getMaintenanceDomain() {
        return this.maintenanceDomain;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((this.title.hashCode() * 31) + this.contentUrl.hashCode()) * 31;
        String str = this.maintenanceDomain;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "TextInstructionRoute(title=" + this.title + ", contentUrl=" + this.contentUrl + ", maintenanceDomain=" + this.maintenanceDomain + ")";
    }
}
