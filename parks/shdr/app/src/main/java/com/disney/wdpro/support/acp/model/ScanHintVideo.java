package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/support/acp/model/ScanHintVideo;", "Ljava/io/Serializable;", "videoUrl", "", "numberOfCycles", "", "<init>", "(Ljava/lang/String;I)V", "getVideoUrl", "()Ljava/lang/String;", "getNumberOfCycles", "()I", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ScanHintVideo implements Serializable {
    private final int numberOfCycles;
    private final String videoUrl;

    public ScanHintVideo(String str, int i) {
        this.videoUrl = str;
        this.numberOfCycles = i;
    }

    public static /* synthetic */ ScanHintVideo copy$default(ScanHintVideo scanHintVideo, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = scanHintVideo.videoUrl;
        }
        if ((i2 & 2) != 0) {
            i = scanHintVideo.numberOfCycles;
        }
        return scanHintVideo.copy(str, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVideoUrl() {
        return this.videoUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getNumberOfCycles() {
        return this.numberOfCycles;
    }

    public final ScanHintVideo copy(String videoUrl, int numberOfCycles) {
        return new ScanHintVideo(videoUrl, numberOfCycles);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanHintVideo)) {
            return false;
        }
        ScanHintVideo scanHintVideo = (ScanHintVideo) other;
        return Intrinsics.areEqual(this.videoUrl, scanHintVideo.videoUrl) && this.numberOfCycles == scanHintVideo.numberOfCycles;
    }

    public final int getNumberOfCycles() {
        return this.numberOfCycles;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public int hashCode() {
        String str = this.videoUrl;
        return ((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.numberOfCycles);
    }

    public String toString() {
        return "ScanHintVideo(videoUrl=" + this.videoUrl + ", numberOfCycles=" + this.numberOfCycles + ")";
    }
}
