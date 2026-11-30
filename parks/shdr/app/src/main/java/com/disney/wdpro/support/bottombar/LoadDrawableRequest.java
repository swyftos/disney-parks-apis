package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/support/bottombar/LoadDrawableRequest;", "", "callBlackIndex", "", "uri", "", "selectedUri", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getCallBlackIndex$disney_support_lib_release", "()I", "setCallBlackIndex$disney_support_lib_release", "(I)V", "getUri", "()Ljava/lang/String;", "getSelectedUri", "component1", "component1$disney_support_lib_release", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LoadDrawableRequest {
    private int callBlackIndex;
    private final String selectedUri;
    private final String uri;

    public LoadDrawableRequest(int i, String uri, String selectedUri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(selectedUri, "selectedUri");
        this.callBlackIndex = i;
        this.uri = uri;
        this.selectedUri = selectedUri;
    }

    public /* synthetic */ LoadDrawableRequest(int i, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -1 : i, str, (i2 & 4) != 0 ? "" : str2);
    }

    public static /* synthetic */ LoadDrawableRequest copy$default(LoadDrawableRequest loadDrawableRequest, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = loadDrawableRequest.callBlackIndex;
        }
        if ((i2 & 2) != 0) {
            str = loadDrawableRequest.uri;
        }
        if ((i2 & 4) != 0) {
            str2 = loadDrawableRequest.selectedUri;
        }
        return loadDrawableRequest.copy(i, str, str2);
    }

    /* JADX INFO: renamed from: component1$disney_support_lib_release, reason: from getter */
    public final int getCallBlackIndex() {
        return this.callBlackIndex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSelectedUri() {
        return this.selectedUri;
    }

    public final LoadDrawableRequest copy(int callBlackIndex, String uri, String selectedUri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(selectedUri, "selectedUri");
        return new LoadDrawableRequest(callBlackIndex, uri, selectedUri);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadDrawableRequest)) {
            return false;
        }
        LoadDrawableRequest loadDrawableRequest = (LoadDrawableRequest) other;
        return this.callBlackIndex == loadDrawableRequest.callBlackIndex && Intrinsics.areEqual(this.uri, loadDrawableRequest.uri) && Intrinsics.areEqual(this.selectedUri, loadDrawableRequest.selectedUri);
    }

    public final int getCallBlackIndex$disney_support_lib_release() {
        return this.callBlackIndex;
    }

    public final String getSelectedUri() {
        return this.selectedUri;
    }

    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.callBlackIndex) * 31) + this.uri.hashCode()) * 31) + this.selectedUri.hashCode();
    }

    public final void setCallBlackIndex$disney_support_lib_release(int i) {
        this.callBlackIndex = i;
    }

    public String toString() {
        return "LoadDrawableRequest(callBlackIndex=" + this.callBlackIndex + ", uri=" + this.uri + ", selectedUri=" + this.selectedUri + ")";
    }
}
