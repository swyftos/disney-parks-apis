package io.flutter.plugins.videoplayer;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0015\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JA\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006 "}, d2 = {"Lio/flutter/plugins/videoplayer/CreationOptions;", Utils.Str.EMPTY_STRING, "uri", Utils.Str.EMPTY_STRING, "formatHint", "Lio/flutter/plugins/videoplayer/PlatformVideoFormat;", "httpHeaders", Utils.Str.EMPTY_STRING, Constants.userAgentKey, "<init>", "(Ljava/lang/String;Lio/flutter/plugins/videoplayer/PlatformVideoFormat;Ljava/util/Map;Ljava/lang/String;)V", "getUri", "()Ljava/lang/String;", "getFormatHint", "()Lio/flutter/plugins/videoplayer/PlatformVideoFormat;", "getHttpHeaders", "()Ljava/util/Map;", "getUserAgent", "toList", Utils.Str.EMPTY_STRING, "equals", Utils.Str.EMPTY_STRING, "other", "hashCode", Utils.Str.EMPTY_STRING, "component1", "component2", "component3", "component4", "copy", "toString", "Companion", "video_player_android_release"}, k = 1, mv = {2, 2, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final /* data */ class CreationOptions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final PlatformVideoFormat formatHint;

    @NotNull
    private final Map<String, String> httpHeaders;

    @NotNull
    private final String uri;

    @Nullable
    private final String userAgent;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/videoplayer/CreationOptions$Companion;", Utils.Str.EMPTY_STRING, "<init>", "()V", "fromList", "Lio/flutter/plugins/videoplayer/CreationOptions;", "pigeonVar_list", Utils.Str.EMPTY_STRING, "video_player_android_release"}, k = 1, mv = {2, 2, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CreationOptions fromList(@NotNull List<? extends Object> pigeonVar_list) {
            Intrinsics.checkNotNullParameter(pigeonVar_list, "pigeonVar_list");
            Object obj = pigeonVar_list.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            PlatformVideoFormat platformVideoFormat = (PlatformVideoFormat) pigeonVar_list.get(1);
            Object obj2 = pigeonVar_list.get(2);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
            return new CreationOptions((String) obj, platformVideoFormat, (Map) obj2, (String) pigeonVar_list.get(3));
        }

        private Companion() {
        }
    }

    public CreationOptions(@NotNull String uri, @Nullable PlatformVideoFormat platformVideoFormat, @NotNull Map<String, String> httpHeaders, @Nullable String str) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(httpHeaders, "httpHeaders");
        this.uri = uri;
        this.formatHint = platformVideoFormat;
        this.httpHeaders = httpHeaders;
        this.userAgent = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreationOptions copy$default(CreationOptions creationOptions, String str, PlatformVideoFormat platformVideoFormat, Map map, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = creationOptions.uri;
        }
        if ((i & 2) != 0) {
            platformVideoFormat = creationOptions.formatHint;
        }
        if ((i & 4) != 0) {
            map = creationOptions.httpHeaders;
        }
        if ((i & 8) != 0) {
            str2 = creationOptions.userAgent;
        }
        return creationOptions.copy(str, platformVideoFormat, map, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlatformVideoFormat getFormatHint() {
        return this.formatHint;
    }

    @NotNull
    public final Map<String, String> component3() {
        return this.httpHeaders;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUserAgent() {
        return this.userAgent;
    }

    @NotNull
    public final CreationOptions copy(@NotNull String uri, @Nullable PlatformVideoFormat formatHint, @NotNull Map<String, String> httpHeaders, @Nullable String userAgent) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(httpHeaders, "httpHeaders");
        return new CreationOptions(uri, formatHint, httpHeaders, userAgent);
    }

    public boolean equals(@Nullable Object other) {
        if (!(other instanceof CreationOptions)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        return MessagesPigeonUtils.INSTANCE.deepEquals(toList(), ((CreationOptions) other).toList());
    }

    @Nullable
    public final PlatformVideoFormat getFormatHint() {
        return this.formatHint;
    }

    @NotNull
    public final Map<String, String> getHttpHeaders() {
        return this.httpHeaders;
    }

    @NotNull
    public final String getUri() {
        return this.uri;
    }

    @Nullable
    public final String getUserAgent() {
        return this.userAgent;
    }

    public int hashCode() {
        return toList().hashCode();
    }

    @NotNull
    public final List<Object> toList() {
        return CollectionsKt.listOf(this.uri, this.formatHint, this.httpHeaders, this.userAgent);
    }

    @NotNull
    public String toString() {
        return "CreationOptions(uri=" + this.uri + ", formatHint=" + this.formatHint + ", httpHeaders=" + this.httpHeaders + ", userAgent=" + this.userAgent + ")";
    }

    public /* synthetic */ CreationOptions(String str, PlatformVideoFormat platformVideoFormat, Map map, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : platformVideoFormat, map, (i & 8) != 0 ? null : str2);
    }
}
