package oj0;

import android.net.Uri;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: oj0.m, reason: from toString */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0081\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0007\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001a\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b\u001f\u0010\"R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u000fR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u0017\u0010\u001e¨\u0006#"}, d2 = {"Loj0/m;", "", "", "id", OTUXParamsKeys.OT_UX_TITLE, "Landroid/net/Uri;", "uri", "", "queryParams", "pathParams", "parentEntryId", "formattedUri", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Landroid/net/Uri;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "f", "c", "Landroid/net/Uri;", "g", "()Landroid/net/Uri;", "d", "Ljava/util/Map;", "e", "()Ljava/util/Map;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseWebView {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String title;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    private final Uri uri;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    private final Map<String, String> queryParams;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    private final Map<String, String> pathParams;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    private final String parentEntryId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    private final Uri formattedUri;

    public DatabaseWebView(@NotNull String str, @NotNull String str2, @Nullable Uri uri, @NotNull Map<String, String> map, @NotNull Map<String, String> map2, @NotNull String str3, @Nullable Uri uri2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, OTUXParamsKeys.OT_UX_TITLE);
        Intrinsics.checkNotNullParameter(map, "queryParams");
        Intrinsics.checkNotNullParameter(map2, "pathParams");
        Intrinsics.checkNotNullParameter(str3, "parentEntryId");
        this.id = str;
        this.title = str2;
        this.uri = uri;
        this.queryParams = map;
        this.pathParams = map2;
        this.parentEntryId = str3;
        this.formattedUri = uri2;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Uri getFormattedUri() {
        return this.formattedUri;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getParentEntryId() {
        return this.parentEntryId;
    }

    @NotNull
    public final Map<String, String> d() {
        return this.pathParams;
    }

    @NotNull
    public final Map<String, String> e() {
        return this.queryParams;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseWebView)) {
            return false;
        }
        DatabaseWebView databaseWebView = (DatabaseWebView) other;
        return Intrinsics.areEqual(this.id, databaseWebView.id) && Intrinsics.areEqual(this.title, databaseWebView.title) && Intrinsics.areEqual(this.uri, databaseWebView.uri) && Intrinsics.areEqual(this.queryParams, databaseWebView.queryParams) && Intrinsics.areEqual(this.pathParams, databaseWebView.pathParams) && Intrinsics.areEqual(this.parentEntryId, databaseWebView.parentEntryId) && Intrinsics.areEqual(this.formattedUri, databaseWebView.formattedUri);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final Uri getUri() {
        return this.uri;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.title.hashCode()) * 31;
        Uri uri = this.uri;
        int iHashCode2 = (((((((iHashCode + (uri == null ? 0 : uri.hashCode())) * 31) + this.queryParams.hashCode()) * 31) + this.pathParams.hashCode()) * 31) + this.parentEntryId.hashCode()) * 31;
        Uri uri2 = this.formattedUri;
        return iHashCode2 + (uri2 != null ? uri2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DatabaseWebView(id=" + this.id + ", title=" + this.title + ", uri=" + this.uri + ", queryParams=" + this.queryParams + ", pathParams=" + this.pathParams + ", parentEntryId=" + this.parentEntryId + ", formattedUri=" + this.formattedUri + ")";
    }
}
