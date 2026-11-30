package com.disney.wdpro.virtualqueue.couchbase.dto.model;

import com.google.android.gms.common.internal.ImagesContract;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u0004J\u0006\u0010\n\u001a\u00020\u000bR\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData;", "", "urlMap", "", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData$ImageDensity;", "", "<init>", "(Ljava/util/Map;)V", ImagesContract.URL, "density", "hasUrls", "", "ImageDensity", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ImageUrlData {
    public static final int $stable = 8;

    @NotNull
    private final Map<ImageDensity, String> urlMap;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData$ImageDensity;", "", "suffix", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getSuffix", "()Ljava/lang/String;", "MDPI", "HDPI", "XHDPI", "XXHDPI", "XXXHDPI", "DEFAULT", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ImageDensity {
        MDPI("-1x"),
        HDPI("-1.5x"),
        XHDPI("-2x"),
        XXHDPI("-3x"),
        XXXHDPI("-4x"),
        DEFAULT("-onesize");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String suffix;

        ImageDensity(String str) {
            this.suffix = str;
        }

        @NotNull
        public static EnumEntries<ImageDensity> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getSuffix() {
            return this.suffix;
        }
    }

    public ImageUrlData(@NotNull Map<ImageDensity, String> map) {
        Intrinsics.checkNotNullParameter(map, "urlMap");
        this.urlMap = map;
    }

    public final boolean hasUrls() {
        return !this.urlMap.isEmpty();
    }

    @Nullable
    public final String url(@NotNull ImageDensity density) {
        Intrinsics.checkNotNullParameter(density, "density");
        String str = this.urlMap.get(density);
        return str == null ? this.urlMap.get(ImageDensity.DEFAULT) : str;
    }
}
