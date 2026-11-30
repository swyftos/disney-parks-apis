package com.disney.wdpro.photopasslib.gallery.ui.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaResolution;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "THUMBNAIL", "MEDIUM", "BASE", "THUMB_ART_CART", "MEDIUM_ART_CART", "INVALID", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum MediaResolution {
    THUMBNAIL("thumb"),
    MEDIUM("medium"),
    BASE("high"),
    THUMB_ART_CART("thumbartcard"),
    MEDIUM_ART_CART("mediumartcard"),
    INVALID("invalid");


    @NotNull
    private final String value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaResolution$Companion;", "", "<init>", "()V", "getType", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaResolution;", "forValue", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        @NotNull
        public final MediaResolution getType(@NotNull String forValue) {
            Intrinsics.checkNotNullParameter(forValue, "forValue");
            switch (forValue.hashCode()) {
                case -1078030475:
                    if (forValue.equals("medium")) {
                        return MediaResolution.MEDIUM;
                    }
                    break;
                case -992862498:
                    if (forValue.equals("mediumartcard")) {
                        return MediaResolution.MEDIUM_ART_CART;
                    }
                    break;
                case 3202466:
                    if (forValue.equals("high")) {
                        return MediaResolution.BASE;
                    }
                    break;
                case 110342614:
                    if (forValue.equals("thumb")) {
                        return MediaResolution.THUMBNAIL;
                    }
                    break;
                case 1487191389:
                    if (forValue.equals("thumbartcard")) {
                        return MediaResolution.THUMB_ART_CART;
                    }
                    break;
            }
            return MediaResolution.INVALID;
        }

        private Companion() {
        }
    }

    MediaResolution(String str) {
        this.value = str;
    }

    @NotNull
    public static EnumEntries<MediaResolution> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    @NotNull
    public static final MediaResolution getType(@NotNull String str) {
        return INSTANCE.getType(str);
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
